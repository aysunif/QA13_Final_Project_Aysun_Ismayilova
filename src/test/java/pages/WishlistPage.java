package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WishlistPage extends BasePage {

    public WishlistPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.urlContains("/beyendiklerim"));
    }
}
