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
}
}
