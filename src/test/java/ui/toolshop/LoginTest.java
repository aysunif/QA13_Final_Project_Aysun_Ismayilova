package ui.toolshop;

import base.ToolshopBaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.toolshop.ToolshopAccountPage;
import pages.toolshop.ToolshopHomePage;
import pages.toolshop.ToolshopLoginPage;
import utils.TestDataUtil;

public class LoginTest extends ToolshopBaseTest {

    @DataProvider(name = "invalidLogins")
    public Object[][] invalidLogins() {
        return new Object[][]{
                {"nouser.one@example.com", "WrongPass1!"},
                {"nouser.two@example.com", "12345678"},
                {"nouser.three@example.com", "abcdef"}
        };
    }

    @Test(groups = {"ui", "smoke"})
    public void verifyLoginWithValidCredentials() {
        ToolshopAccountPage accountPage = new ToolshopHomePage(driver)
                .goToLoginPage()
                .loginAs(TestDataUtil.DEFAULT_CUSTOMER_EMAIL, TestDataUtil.DEFAULT_CUSTOMER_PASSWORD);

        Assert.assertEquals(accountPage.getUserName(), TestDataUtil.DEFAULT_CUSTOMER_NAME,
                "Girişdən sonra menyuda istifadəçinin adı göstərilməlidir");
    }

    @Test(dataProvider = "invalidLogins", groups = {"ui", "regression"})
    public void verifyErrorOnInvalidLogin(String email, String password) {
        ToolshopLoginPage loginPage = new ToolshopHomePage(driver)
                .goToLoginPage()
                .submitCredentials(email, password);

        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid email or password",
                "Yanlış məlumatla girişdə xəta mesajı göstərilməlidir: " + email);
    }

    @Test(groups = {"ui", "regression"})
    public void verifyLogout() {
        ToolshopLoginPage loginPage = new ToolshopHomePage(driver)
                .goToLoginPage()
                .loginAs(TestDataUtil.DEFAULT_CUSTOMER_EMAIL, TestDataUtil.DEFAULT_CUSTOMER_PASSWORD)
                .signOut();

        Assert.assertTrue(loginPage.getCurrentUrl().contains("/auth/login"),
                "Çıxışdan sonra giriş səhifəsi açılmalıdır");
        Assert.assertTrue(loginPage.isLoggedOut(),
                "Çıxışdan sonra istifadəçi menyusu görünməməlidir");
    }
}
