package shop;

import base.BaseTest;
import flow.ShopProductFlow;
import org.junit.Assert;
import org.junit.Test;
import pages.ShopPage;

import java.util.List;

public class ShoppingTest extends BaseTest {
    private ShopProductFlow shopProductFlow;
    private ShopPage shopPage;
    @Test
    public void testShoppingBag() {
        shopProductFlow = new ShopProductFlow(page);
        shopProductFlow.shopBag();
       // Assert.assertTrue("Shopping failed", shopProductFlow.isShopBagSuccessful());

        shopPage = new ShopPage(page);
        String cartCount = shopPage.getCartIcon();
        Assert.assertEquals(cartCount, "1", "Cart should show 1 item at least");

        List<String> cartItems = shopPage.getCartItems();
        Assert.assertTrue("Bag not found in cart",cartItems.contains("Vintage Leather Shoulder Bag"));
    }
}
