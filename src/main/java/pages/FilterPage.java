package pages;

import com.microsoft.playwright.Page;

public class FilterPage {
    private final Page page;

    public FilterPage(Page page) {
        this.page = page;
    }

    private static final String BAGS_FILTER_BUTTON = "button:has-text('Bags & Luggage')";
    private static final String BEAUTY_AND_CARE_FILTER = "button:has-text('Beauty & Care')";
    private static final String MIN_PRICE_INPUT = "input[placeholder='Min']";
    private static final String MAX_PRICE_INPUT = "input[placeholder='Max']";

    public void clickBagsFilter() {
        page.locator(BAGS_FILTER_BUTTON).click();
    }
    public void clickBeautyAndBagFilter() {
        page.locator(BEAUTY_AND_CARE_FILTER).click();
    }
    public boolean isBagsFilterVisible() {
        return page.locator(BAGS_FILTER_BUTTON).isVisible();
    }
    public boolean isBeautyAndCareFilterVisible() {
        return page.locator(BEAUTY_AND_CARE_FILTER).isVisible();
    }
    public void setMinPrice(String minValue) {
        page.fill(MIN_PRICE_INPUT, minValue);
    }

    public void setMaxPrice(String maxValue) {
        page.fill(MAX_PRICE_INPUT, maxValue);
    }

    public String getMinPrice() {
        return page.locator(MIN_PRICE_INPUT).inputValue();
    }

    public String getMaxPrice() {
        return page.locator(MAX_PRICE_INPUT).inputValue();
    }
}