package ui;

import base.BaseTest;
import models.ProductInfo;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.CartPage;
import pages.HomePage;
import pages.SearchResultsPage;

public class CartTest extends BaseTest {

    private CartPage addFirstProductAndOpenCart(ProductInfo[] added) {
        SearchResultsPage results = new HomePage(driver)
                .closePopupIfPresent()
                .searchFor("samsung");
        added[0] = results.getFirstPurchasableProduct();
        return results.addFirstPurchasableProductToCart().goToCart();
    }

    @Test(groups = {"ui", "smoke"})
    public void verifyProductAddedToCart() {
        ProductInfo[] added = new ProductInfo[1];
        CartPage cartPage = addFirstProductAndOpenCart(added);
        ProductInfo expected = added[0];

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(cartPage.getProductName(), expected.getName(),
                "Səbətdəki məhsulun adı kartdakı ilə eyni olmalıdır");
        softAssert.assertEquals(cartPage.getProductPrice().compareTo(expected.getPrice()), 0,
                "Səbətdəki qiymət kartdakı ilə eyni olmalıdır. Gözlənilən: " + expected.getPrice()
                        + ", amma: " + cartPage.getProductPrice());
        softAssert.assertEquals(cartPage.getQuantity(), 1,
                "Yeni əlavə olunan məhsulun sayı 1 olmalıdır");
        softAssert.assertAll();
    }

    @Test(groups = {"ui", "regression"})
    public void verifyProductRemovedFromCart() {
        CartPage cartPage = addFirstProductAndOpenCart(new ProductInfo[1]);

        cartPage.removeProduct();

        Assert.assertTrue(cartPage.isEmpty(), "Silmədən sonra səbətdə məhsul qalmamalıdır");
    }
}