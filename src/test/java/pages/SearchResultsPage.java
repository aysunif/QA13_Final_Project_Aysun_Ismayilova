package pages;

import models.ProductInfo;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.PriceUtils;

import java.util.ArrayList;
import java.util.List;

public class SearchResultsPage extends BasePage {

    private final By productNames = By.cssSelector("#productGridItems a.product__name");
    private final By productCards = By.cssSelector("#productGridItems .product");
    private final By cardName = By.cssSelector("a.product__name");
    private final By cardPrice = By.cssSelector(".product__flex-right:not(.d-none) .new-price");
    private final By cardAddToCartButton =
            By.cssSelector(".product__flex-right:not(.d-none) a.product-add-to-cart");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getProductNames() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productNames));
        List<String> names = new ArrayList<>();
        for (WebElement element : driver.findElements(productNames)) {
            names.add(element.getText().trim());
        }
        return names;
    }

    public ProductInfo getFirstPurchasableProduct() {
        WebElement card = findFirstPurchasableCard();
        String name = card.findElement(cardName).getText().trim();
        String price = card.findElement(cardPrice).getText();
        return new ProductInfo(name, PriceUtils.parse(price));
    }

    public BasketPopup addFirstPurchasableProductToCart() {
        WebElement card = findFirstPurchasableCard();
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(card.findElement(cardAddToCartButton)));
        scrollToCenter(button);
        button.click();
        return new BasketPopup(driver);
    }

    private WebElement findFirstPurchasableCard() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productCards));
        for (WebElement card : driver.findElements(productCards)) {
            boolean hasButton = !card.findElements(cardAddToCartButton).isEmpty();
            boolean hasPrice = !card.findElements(cardPrice).isEmpty();
            if (hasButton && hasPrice) {
                return card;
            }
        }
        throw new NoSuchElementException("Səbətə əlavə edilə bilən məhsul tapılmadı");
    }
}