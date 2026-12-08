package pages.toolshop;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;

public class ToolshopLoginPage extends BasePage {

    private final By emailInput = By.cssSelector("input#email");
    private final By passwordInput = By.cssSelector("input#password");
    private final By loginButton = By.cssSelector("input.btnSubmit");
    private final By errorMessage = By.cssSelector(".help-block");
    private final By registerLink = By.cssSelector("a[data-test='register-link']");
    private final By userMenu = By.cssSelector("button#menu");

    public ToolshopLoginPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.urlContains("/auth/login"));
    }

    public ToolshopLoginPage submitCredentials(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(loginButton);
        return this;
    }

    public ToolshopAccountPage loginAs(String email, String password) {
        submitCredentials(email, password);
        return new ToolshopAccountPage(driver);
    }

    public ToolshopRegisterPage goToRegisterPage() {
        click(registerLink);
        return new ToolshopRegisterPage(driver);
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText().trim();
    }

    public boolean isLoggedOut() {
        try {
            wait.until(ExpectedConditions.numberOfElementsToBe(userMenu, 0));
            return true;
        } catch (TimeoutException menuStillVisible) {
            return false;
        }
    }
}
