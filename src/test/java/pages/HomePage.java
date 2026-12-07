package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {

    private final By popupCloseButton = By.cssSelector("button[data-popup-close]");
    private final By searchInput = By.cssSelector("label.form-group #header__search-input");
    private final By searchButton = By.cssSelector("#header__search-button");
    private final By cabinetLink = By.cssSelector("a[href*='/giris']");
    private final By basketLink = By.cssSelector("a.header__tools__item--basket");
    private final By compareLink = By.cssSelector(".header__tools__item--compare");
    private final By wishlistLink = By.cssSelector(".header__tools__item--heart");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage closePopupIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(popupCloseButton))
                    .click();
        } catch (TimeoutException popupNotShown) {
            // popup həmişə çıxmır, bu normal haldır
        }
        return this;
    }

    public SearchResultsPage searchFor(String keyword) {
        type(searchInput, keyword);
        click(searchButton);
        wait.until(ExpectedConditions.urlContains("/mehsullar"));
        return new SearchResultsPage(driver);
    }

    public LoginPage goToLoginPage() {
        click(cabinetLink);
        return new LoginPage(driver);
    }

    public CartPage goToCart() {
        click(basketLink);
        return new CartPage(driver);
    }

    public String getCartLinkHref() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(basketLink))
                .getAttribute("href");
    }

    public ComparePage goToComparePage() {
        click(compareLink);
        return new ComparePage(driver);
    }

    public WishlistPage goToWishlistPage() {
        click(wishlistLink);
        return new WishlistPage(driver);
    }
}