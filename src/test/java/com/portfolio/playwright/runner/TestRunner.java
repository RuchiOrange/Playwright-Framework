package com.portfolio.playwright.runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.portfolio.playwright.steps",
                "com.portfolio.playwright.hooks"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        }
)
public class TestRunner extends AbstractTestNGCucumberTests {
    @Override @DataProvider(parallel=false) public Object[][] scenarios() {
        return super.scenarios(); }
}
