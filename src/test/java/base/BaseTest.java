package base;

import com.microsoft.playwright.Page;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import pages.LoginPage;
import utils.ConfigLoader;
import utils.PlaywrightFactory;

public  class BaseTest {
protected static Page page;
private LoginPage loginPage;
    @BeforeClass
    public static void setUp() {
ConfigLoader.setup();
        page = PlaywrightFactory.createPage();
    }

    @AfterClass
    public static void teardown() {
        PlaywrightFactory.close();
    }
}
