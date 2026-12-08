package pages.toolshop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

public class ToolshopHomePage extends BasePage {

    private final By signInLink =
            By.cssSelector("#navbarSupportedContent .nav-link[href='/auth/login']");

    public ToolshopHomePage(WebDriver driver) {
        super(driver);
    }

    public ToolshopLoginPage goToLoginPage() {
        click(signInLink);
        return new ToolshopLoginPage(driver);
    }
}
