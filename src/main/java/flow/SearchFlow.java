package flow;

import com.microsoft.playwright.Page;
import pages.LoginPage;

public class SearchFlow {
    private LoginPage loginPage;
    private LoginFlow loginFlow;
    private static Page page;

    public SearchFlow(Page page) {
        this.page = page;
        this.loginPage = new LoginPage(page);
    }
    public void searchForBags() {
        loginFlow = new LoginFlow(page);
        loginFlow.loginAsAdmin();
        loginPage.searchProduct();
    }
    public void searchForLaptopSleeve() {
        loginFlow = new LoginFlow(page);
        loginFlow.loginAsAdmin();
        loginPage.searchLaptopSleeveProduct();
    }
    public void searchForBoxer() {
        loginFlow = new LoginFlow(page);
        loginFlow.loginAsAdmin();
        loginPage.searchUnkownProduct();
    }
}
