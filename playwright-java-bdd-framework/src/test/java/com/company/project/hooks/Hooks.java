package com.company.project.hooks;

import com.company.project.utils.ConfigReader;
import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Hooks {

    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    @Before
    public void setUp() {
        String browserName = ConfigReader.get("browser").trim().toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");

        System.out.println("===== HOOK BEFORE STARTED =====");
        System.out.println("Browser selected: " + browserName);
        System.out.println("Headless mode: " + headless);

        playwright = Playwright.create();

        browser = launchChromeLocal(headless);
        context = browser.newContext();
        page = context.newPage();

        System.out.println("===== BROWSER OPENED SUCCESSFULLY =====");
    }

    private Browser launchChromeLocal(boolean headless) {
        Path chromePath = Paths.get("C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe");

        System.out.println("Chrome executable path: " + chromePath);

        if (!Files.exists(chromePath)) {
            throw new IllegalStateException("Chrome not found at: " + chromePath);
        }

        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(headless)
                .setSlowMo(300)
                .setExecutablePath(chromePath);

        return playwright.chromium().launch(launchOptions);
    }

    @After
    public void tearDown() {
        if (context != null) {
            context.close();
        }

        if (browser != null) {
            browser.close();
        }

        if (playwright != null) {
            playwright.close();
        }
    }

    public static Page getPage() {
        if (page == null) {
            throw new IllegalStateException("Playwright page is not initialized. Check Hooks setup.");
        }

        return page;
    }
}