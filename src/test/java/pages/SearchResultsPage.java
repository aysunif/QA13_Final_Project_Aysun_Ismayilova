package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class SearchResultsPage extends BasePage {

    private final By productNames = By.cssSelector("#productGridItems a.product__name");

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
}