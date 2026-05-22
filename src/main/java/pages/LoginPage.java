package pages;

import com.microsoft.playwright.Page;
import utils.ConfigLoader;

public class LoginPage {
    private Page page;

    public LoginPage(Page page) {
        this.page = page;
    }
    public void navigate() {
        page.navigate(ConfigLoader.get("base_url"));
    }

    public void login(String email, String password) {
        page.click("text=Sign in");
        page.fill("input[type='email']", email);
        page.fill("input[type='password']", password);
        page.click("button[type='submit']");
        page.waitForURL("**/home");
    }
    public void loginForInvalid(String email, String password) {
        page.click("text=Sign in");
        page.fill("input[type='email']", email);
        page.fill("input[type='password']", password);
        page.click("button[type='submit']");
    }

    public void loginWithEmptyField(String email) {
        page.click("text=Sign in");
        page.fill("input[type='email']", email);
        page.click("button[type='submit']");
    }
}
