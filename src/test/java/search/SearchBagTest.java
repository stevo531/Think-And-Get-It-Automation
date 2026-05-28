package search;

import base.BaseTest;
import flow.LoginFlow;
import flow.SearchFlow;
import org.junit.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SearchBagTest extends BaseTest {
    private LoginFlow loginFlow;
    private SearchFlow searchFlow;

    @Test
    public void testSearchForBag() {
        loginFlow = new LoginFlow(page);
        searchFlow = new SearchFlow(page);
        searchFlow.searchForBags();
        assertThat(page.locator("text=Pack Belt Bag")).isVisible();
    }

}
