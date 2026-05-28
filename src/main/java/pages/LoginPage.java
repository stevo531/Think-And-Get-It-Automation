package pages;

import com.microsoft.playwright.Locator;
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
    public void searchProduct() {
      //  Locator searchIcon = page.locator("svg.lucide-search");
        page.locator("button:has(.lucide-search)").click();
       Locator searchInput = page.getByPlaceholder(
                "Search products, brands, categories..."
        );
        searchInput.fill("bags");
    }
    public void searchLaptopSleeveProduct() {
        page.locator("button:has(.lucide-search)").click();
        Locator searchInput = page.getByPlaceholder(
                "Search products, brands, categories..."
        );
        searchInput.fill("laptop sleeve");
    }
    public void searchUnkownProduct() {
        page.locator("button:has(.lucide-search)").click();
        Locator searchInput = page.getByPlaceholder(
                "Search products, brands, categories..."
        );
        searchInput.fill("boxer");
    }

    public void loginWithEmptyField(String email) {
        page.click("text=Sign in");
        page.fill("input[type='email']", email);
        page.click("button[type='submit']");
    }
}
