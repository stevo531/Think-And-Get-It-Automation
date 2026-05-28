package flow;

import com.microsoft.playwright.Page;
import pages.ShopPage;

public class ShopProductFlow {
    private LoginFlow loginFlow;
    private ShopProductFlow shopProductFlow;
    private ShopPage shopPage;
    private static Page page;

public ShopProductFlow(Page page){
    this.page = page;
    this.shopPage = new ShopPage(page);
    this.loginFlow = new LoginFlow(page);
}

public void shopBag() {
    loginFlow.loginAsAdmin();
    shopPage.shopVintageBag();
}
public Boolean isShopBagSuccessful() {
    return page.url().contains("**/vintage-/**");
}
}
