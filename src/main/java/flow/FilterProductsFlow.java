package flow;

import com.microsoft.playwright.Page;
import pages.FilterPage;
import pages.LoginPage;

public class FilterProductsFlow{
    private Page page;
    private  FilterPage filterPage;
    private LoginFlow loginFlow;
    private ShopProductFlow shopProductFlow;
    public FilterProductsFlow(Page page) {
        this.filterPage = new FilterPage(page);
        this.loginFlow = new LoginFlow(page);
        this.shopProductFlow = new ShopProductFlow(page);
        this.page = page;

    }

    public void applyBagsFilter() {
        loginFlow.loginAsAdmin();
        page.click("text='Shop Now'");
        filterPage.clickBagsFilter();
    }
    public void applyBeautyFilter() {
        loginFlow.loginAsAdmin();
        page.click("text='Shop Now'");
        filterPage.clickBeautyAndBagFilter();
    }

    public boolean isBagsFilterApplied() {
        return filterPage.isBagsFilterVisible();
    }
    public boolean isBeautyFilterApplied() {
        return filterPage.isBeautyAndCareFilterVisible();
    }
    public void applyPriceFilter(String min, String max) {
        loginFlow.loginAsAdmin();
        page.click("text='Shop Now'");
        filterPage.setMinPrice(min);
        filterPage.setMaxPrice(max);
        // If there’s a submit/apply button, click it here
        // page.click("button:has-text('Apply')");
    }

    public boolean isPriceFilterApplied(String expectedMin, String expectedMax) {
        return filterPage.getMinPrice().equals(expectedMin)
                && filterPage.getMaxPrice().equals(expectedMax);
    }
}
