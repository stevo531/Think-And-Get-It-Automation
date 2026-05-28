package filter;

import base.BaseTest;
import flow.FilterProductsFlow;
import flow.LoginFlow;
import org.junit.Assert;
import org.junit.Test;
import pages.LoginPage;

public class FilterBeautyAndCareTest extends BaseTest {
private FilterProductsFlow filterProductsFlow;
private LoginFlow loginFlow;

@Test
public void testBeautyFilter() {
        filterProductsFlow = new FilterProductsFlow(page);
        loginFlow = new LoginFlow(page);
        filterProductsFlow.applyBeautyFilter();

        Assert.assertTrue("Beauty & Care filter should be visible",
                filterProductsFlow.isBeautyFilterApplied());
    }
}
