package org.caloidoscope.test.ui;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

public class BaseUITest {
    static Playwright playwright;
    static Browser browser;
    Page page;

    @BeforeAll
    static void setupAll() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    }


    @AfterAll
    static void teardownAll() {
        browser.close();
        playwright.close();
    }
}