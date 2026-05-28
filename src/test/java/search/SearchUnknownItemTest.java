package search;

import base.BaseTest;
import flow.LoginFlow;
import flow.SearchFlow;
import org.junit.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SearchUnknownItemTest extends BaseTest {
    private SearchFlow searchFlow;
    private LoginFlow loginFlow;

    @Test
    public void searchunknownItem() {
        searchFlow = new SearchFlow(page);
        loginFlow = new LoginFlow(page);
        searchFlow.searchForBoxer();
        assertThat(page.locator("text=Boxer")).not().isVisible();

    }
}
