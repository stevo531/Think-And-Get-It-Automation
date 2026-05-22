package login;

import base.BaseTest;
import flow.LoginFlow;
import org.junit.Assert;
import org.junit.Test;

public class LoginTest extends BaseTest {
    private LoginFlow loginFlow;

    @Test
    public void testAdminLogin() {
        loginFlow = new LoginFlow(page);
        loginFlow.loginAsAdmin();
        Assert.assertTrue("Login failed", LoginFlow.isLoginSuccesful());

    }

    @Test
    public void testInvalidLogin() {
        loginFlow = new LoginFlow(page);
        loginFlow.loginWithInvalidCredentials();
        Assert.assertTrue("Invalid login failed", LoginFlow.isLoginFail());
    }

    @Test
    public void testEmptyPasswordLogin() {
        loginFlow = new LoginFlow(page);
        loginFlow.loginWithEmptyPassword();
        Assert.assertTrue("Empty field login failed", LoginFlow.isLoginFail());
    }
}
