package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BasketPopup extends BasePage {

    private final By popupBody = By.cssSelector("#AccountBasketAjaxModal .popup__body");
    private final By goToCartButton = By.cssSelector("#AccountBasketAjaxModal .popup__footer > .btn-green");

    public BasketPopup(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(popupBody));
    }

    public CartPage goToCart() {
        click(goToCartButton);
        return new CartPage(driver);
    }
}