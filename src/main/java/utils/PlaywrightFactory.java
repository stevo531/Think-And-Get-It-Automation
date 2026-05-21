package utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {
    private static Playwright playwright;
    private static Browser browser;

public static Page createPage() {
    playwright = Playwright.create();
    browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    return browser.newPage();
}
public static void close() {
    browser.close();
    playwright.close();
}
}
