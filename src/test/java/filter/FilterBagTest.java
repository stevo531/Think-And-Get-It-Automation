package filter;

import base.BaseTest;
import flow.FilterProductsFlow;
import flow.LoginFlow;
import org.junit.Assert;
import org.junit.Test;

public class FilterBagTest extends BaseTest {
    private FilterProductsFlow filterProductsFlow;
    private LoginFlow loginFlow;
    @Test
    public void testBagsFilter() {

        filterProductsFlow = new FilterProductsFlow(page);
        loginFlow = new LoginFlow(page);
        filterProductsFlow.applyBagsFilter();

        Assert.assertTrue("Bags & Luggage filter should be visible",
                filterProductsFlow.isBagsFilterApplied());
    }
}
