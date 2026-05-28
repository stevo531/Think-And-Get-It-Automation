package filter;

import base.BaseTest;
import com.microsoft.playwright.Page;
import flow.FilterProductsFlow;
import flow.LoginFlow;
import org.junit.Assert;
import org.junit.Test;
import pages.FilterPage;

import java.util.List;



public class FilterPriceTest extends BaseTest {
   private FilterPage filterPage;
   private FilterProductsFlow filterProductsFlow;
   private LoginFlow loginFlow;

    @Test
    public void testPriceFilter() {
        filterProductsFlow = new FilterProductsFlow(page);
        loginFlow = new LoginFlow(page);
        filterProductsFlow.applyPriceFilter("10", "30");

        Assert.assertTrue("Price filter not applied correctly",
                filterProductsFlow.isPriceFilterApplied("10", "30"));

        List<String> productPrices = page.locator("span.product-price").allTextContents();
        for (String price : productPrices) {
            int value = Integer.parseInt(price.replace("$", "").trim());
            Assert.assertTrue("Product price out of range: " + value,
                    value >= 10 && value <= 30);
        }
    }

}
