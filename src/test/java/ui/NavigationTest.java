package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ComparePage;
import pages.HomePage;
import pages.LoginPage;
import pages.WishlistPage;

public class NavigationTest extends BaseTest {

    @Test(groups = {"ui", "regression"})
    public void verifyLoginPageOpensFromHeader() {
        LoginPage loginPage = new HomePage(driver)
                .closePopupIfPresent()
                .goToLoginPage();

        Assert.assertTrue(loginPage.getCurrentUrl().contains("/giris"),
                "Şəxsi kabinet düyməsi giriş səhifəsinə aparmalıdır");
        Assert.assertTrue(loginPage.getTitle().contains("Daxil ol"),
                "Giriş səhifəsinin başlığında 'Daxil ol' olmalıdır");
    }

    @Test(groups = {"ui", "regression"})
    public void verifyCartLinkPointsToCartPage() {
        String href = new HomePage(driver).closePopupIfPresent().getCartLinkHref();

        Assert.assertTrue(href.contains("/sebet"),
                "Səbət düyməsinin linki /sebet səhifəsinə aparmalıdır, amma: " + href);
    }

    @Test(groups = {"ui", "regression"})
    public void verifyEmptyComparePageOpens() {
        ComparePage comparePage = new HomePage(driver)
                .closePopupIfPresent()
                .goToComparePage();

        Assert.assertTrue(comparePage.getCurrentUrl().contains("/muqayise"),
                "Müqayisə düyməsi müqayisə səhifəsini açmalıdır");
    }

    @Test(groups = {"ui", "regression"})
    public void verifyEmptyWishlistPageOpens() {
        WishlistPage wishlistPage = new HomePage(driver)
                .closePopupIfPresent()
                .goToWishlistPage();

        Assert.assertTrue(wishlistPage.getCurrentUrl().contains("/beyendiklerim"),
                "Bəyəndim düyməsi seçilmişlər səhifəsini açmalıdır");
    }
}