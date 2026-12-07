package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ComparePage extends BasePage {

    public ComparePage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.urlContains("/muqayise"));
    }
}