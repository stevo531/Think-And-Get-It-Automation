package pages;

import com.microsoft.playwright.Page;

import java.util.List;

public class ShopPage {
    private Page page;

    public ShopPage(Page page) {
        this.page = page;

    }

    public void shopVintageBag() {
        page.click("text='Shop Now'");
        page.click("img[alt='Vintage Leather Shoulder Bag']");
        page.click("button[title='Black']");
        page.click("text=Add to Cart");
    }
    public String getCartIcon() {
        return page.locator("button.btn-icon relative").textContent();
    }

    public List<String> getCartItems() {
        return page.locator("div.card a.font-body").allTextContents();
    }
}
