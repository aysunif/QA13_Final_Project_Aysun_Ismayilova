package ui.toolshop;

import api.ApiSpec;
import api.UserApi;
import base.ToolshopBaseTest;
import models.UserData;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.toolshop.ToolshopAccountPage;
import pages.toolshop.ToolshopHomePage;
import pages.toolshop.ToolshopLoginPage;

public class LoginTest extends ToolshopBaseTest {

    private final UserApi userApi = new UserApi(ApiSpec.create());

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
        UserData user = userApi.createUser();

        ToolshopAccountPage accountPage = new ToolshopHomePage(driver)
                .goToLoginPage()
                .loginAs(user.getEmail(), user.getPassword());

        Assert.assertEquals(accountPage.getUserName(), user.getFullName(),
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
        UserData user = userApi.createUser();

        ToolshopLoginPage loginPage = new ToolshopHomePage(driver)
                .goToLoginPage()
                .loginAs(user.getEmail(), user.getPassword())
                .signOut();

        Assert.assertTrue(loginPage.getCurrentUrl().contains("/auth/login"),
                "Çıxışdan sonra giriş səhifəsi açılmalıdır");
        Assert.assertTrue(loginPage.isLoggedOut(),
                "Çıxışdan sonra istifadəçi menyusu görünməməlidir");
    }
}