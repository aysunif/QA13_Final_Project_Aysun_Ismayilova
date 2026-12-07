package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.PriceUtils;

import java.math.BigDecimal;

public class CartPage extends BasePage {

    private final By productName = By.cssSelector(".product__body__content > .product__name");
    private final By productPrice = By.cssSelector(".product__body__price__counter .new-price");
    private final By quantityInput = By.cssSelector(".counter > input.basket-counter");
    private final By deleteButton = By.cssSelector("a.basket__content__item__delete");

    public CartPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.urlContains("/sebet"));
    }

    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText().trim();
    }

    public BigDecimal getProductPrice() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText();
        return PriceUtils.parse(text);
    }

    public int getQuantity() {
        String value = wait.until(ExpectedConditions.visibilityOfElementLocated(quantityInput))
                .getAttribute("value");
        return Integer.parseInt(value.trim());
    }

    public CartPage removeProduct() {
        click(deleteButton);
        wait.until(ExpectedConditions.numberOfElementsToBe(deleteButton, 0));
        return this;
    }

    public boolean isEmpty() {
        return driver.findElements(deleteButton).isEmpty();
    }
}