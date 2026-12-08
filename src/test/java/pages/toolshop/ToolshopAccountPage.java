package pages.toolshop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;

public class ToolshopAccountPage extends BasePage {

    private final By userMenu = By.cssSelector("button#menu");
    private final By signOutLink = By.cssSelector("a[data-test='nav-sign-out']");

    public ToolshopAccountPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(userMenu));
    }

    public String getUserName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(userMenu)).getText().trim();
    }

    public ToolshopLoginPage signOut() {
        click(userMenu);
        click(signOutLink);
        return new ToolshopLoginPage(driver);
    }
}
