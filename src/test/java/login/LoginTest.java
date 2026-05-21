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
}
