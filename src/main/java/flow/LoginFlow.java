package flow;

import com.microsoft.playwright.Page;
import pages.LoginPage;

public class LoginFlow {
    private LoginPage loginPage;
    private static Page page;

    public LoginFlow(Page page) {
        this.page = page;
        this.loginPage = new LoginPage(page);
    }

    public void loginAsAdmin() {
        loginPage.navigate();
        loginPage.login("admin@thinkandgetit.com", "Admin@123456");
    }

    public static Boolean isLoginSuccesful() {
        System.out.println(page.url());
        return page.url().contains("/home");
    }
}
