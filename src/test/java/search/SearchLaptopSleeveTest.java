package search;

import base.BaseTest;
import com.microsoft.playwright.Page;
import flow.LoginFlow;
import flow.SearchFlow;
import org.junit.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SearchLaptopSleeveTest extends BaseTest {
    private LoginFlow loginFlow;
    private SearchFlow searchFlow;

    @Test
    public void testSearchForLaptopSleeve() {
        loginFlow = new LoginFlow(page);
        searchFlow = new SearchFlow(page);
        searchFlow.searchForLaptopSleeve();
        assertThat(page.locator("text=Laptop Sleeve 15.6 Inch").first()).isVisible();
    }
}
