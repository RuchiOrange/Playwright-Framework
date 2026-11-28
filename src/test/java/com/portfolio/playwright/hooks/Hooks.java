package com.portfolio.playwright.hooks;
import com.microsoft.playwright.Page;
import com.portfolio.playwright.driver.BrowserManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Hooks {
    @Before public void beforeScenario() { BrowserManager.start(); }
    @After public void afterScenario(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                byte[] screenshot=BrowserManager.page().screenshot(new Page.ScreenshotOptions().setFullPage(true));
                scenario.attach(screenshot, "image/png", "Failure screenshot");
                Path folder=Paths.get("target","screenshots"); Files.createDirectories(folder);
                Files.write(folder.resolve(safeName(scenario.getName())+".png"), screenshot);
            }
        } catch (Exception e) { System.err.println("Failure evidence could not be saved: "+e.getMessage()); }
        finally { BrowserManager.stop(); }
    }
    private String safeName(String name) { return name.replaceAll("[^a-zA-Z0-9-_]", "_"); }
}
