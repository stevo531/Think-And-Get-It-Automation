package flow;

import com.microsoft.playwright.Page;
import pages.LoginPage;
import utils.ConfigLoader;

import java.io.ObjectInputFilter;

public class LoginFlow {
    private LoginPage loginPage;
    private static Page page;

    public LoginFlow(Page page) {
        this.page = page;
        this.loginPage = new LoginPage(page);
    }

    public void loginAsAdmin() {
        String email = ConfigLoader.get("admin_email");
        String password = ConfigLoader.get("admin_password");
        loginPage.navigate();
        loginPage.login(email, password);
    }

    public void loginWithInvalidCredentials() {
        String email = ConfigLoader.get("invalid_email");
        String password = ConfigLoader.get("invalid_pass");
        loginPage.navigate();
        loginPage.loginForInvalid(email, password);
    }

    public void loginWithEmptyPassword() {
        String email = ConfigLoader.get("invalid_email");
        loginPage.navigate();
        loginPage.loginWithEmptyField(email);
    }
    public static Boolean isLoginSuccesful() {
        System.out.println(page.url());
        return page.url().contains("/home");
    }

    public static Boolean isLoginFail() {
        System.out.println(page.url());
        return page.url().contains("/login");
    }
}
