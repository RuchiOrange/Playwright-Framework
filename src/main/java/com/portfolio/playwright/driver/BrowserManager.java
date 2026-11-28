package com.portfolio.playwright.driver;

import com.microsoft.playwright.*;
import com.portfolio.playwright.config.ConfigReader;

public final class BrowserManager {
    private static final ThreadLocal<Playwright> PLAYWRIGHT = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();
    private BrowserManager() {}

    public static void start() {
        Playwright playwright = Playwright.create(); PLAYWRIGHT.set(playwright);
        String browserName = ConfigReader.get("browser", "chromium").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless", true);
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions().setHeadless(headless);
        Browser browser = switch (browserName) {
            case "firefox" -> playwright.firefox().launch(launchOptions);
            case "webkit" -> playwright.webkit().launch(launchOptions);
            default -> playwright.chromium().launch(launchOptions);
        };
        BROWSER.set(browser);
        BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1440, 900));
        CONTEXT.set(context); PAGE.set(context.newPage());
        PAGE.get().setDefaultTimeout(Double.parseDouble(ConfigReader.get("timeout", "10000")));
    }
    public static Page page() { if (PAGE.get() == null) throw new IllegalStateException("Browser is not started. Check Hooks."); return PAGE.get(); }
    public static void stop() {
        try { if (CONTEXT.get() != null) CONTEXT.get().close(); } finally {
            try { if (BROWSER.get() != null) BROWSER.get().close(); } finally { if (PLAYWRIGHT.get() != null) PLAYWRIGHT.get().close(); clear(); }
        }
    }
    private static void clear() { PAGE.remove(); CONTEXT.remove(); BROWSER.remove(); PLAYWRIGHT.remove(); }
}
