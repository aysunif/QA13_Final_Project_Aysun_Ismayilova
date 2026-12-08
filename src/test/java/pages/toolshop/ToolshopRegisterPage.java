package pages.toolshop;

import models.UserData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import pages.BasePage;

public class ToolshopRegisterPage extends BasePage {

    private static final String DATE_OF_BIRTH = "1990-01-15";
    private static final String STREET = "Test Street";
    private static final String HOUSE_NUMBER = "10";
    private static final String POSTAL_CODE = "1000";
    private static final String CITY = "Baku";
    private static final String STATE = "Baku";
    private static final String PHONE = "0501234567";

    private final By firstNameInput = By.cssSelector("[data-test='first-name']");
    private final By lastNameInput = By.cssSelector("[data-test='last-name']");
    private final By dateOfBirthInput = By.cssSelector("[data-test='dob']");
    private final By streetInput = By.cssSelector("[data-test='street']");
    private final By houseNumberInput = By.cssSelector("[data-test='house_number']");
    private final By postalCodeInput = By.cssSelector("[data-test='postal_code']");
    private final By cityInput = By.cssSelector("[data-test='city']");
    private final By stateInput = By.cssSelector("[data-test='state']");
    private final By countrySelect = By.cssSelector("[data-test='country']");
    private final By phoneInput = By.cssSelector("[data-test='phone']");
    private final By emailInput = By.cssSelector("[data-test='email']");
    private final By passwordInput = By.cssSelector("[data-test='password']");
    private final By registerButton = By.cssSelector("[data-test='register-submit']");

    public ToolshopRegisterPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
    }

    public ToolshopLoginPage register(UserData user) {
        type(firstNameInput, user.getFirstName());
        type(lastNameInput, user.getLastName());
        setValueWithJs(dateOfBirthInput, DATE_OF_BIRTH);
        type(streetInput, STREET);
        type(houseNumberInput, HOUSE_NUMBER);
        type(postalCodeInput, POSTAL_CODE);
        type(cityInput, CITY);
        type(stateInput, STATE);
        selectFirstCountry();
        type(phoneInput, PHONE);
        type(emailInput, user.getEmail());
        type(passwordInput, user.getPassword());
        click(registerButton);
        return new ToolshopLoginPage(driver);
    }

    private void selectFirstCountry() {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(countrySelect)));
        select.selectByIndex(1);
    }
}
