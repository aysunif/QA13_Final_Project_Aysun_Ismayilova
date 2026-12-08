package ui.toolshop;

import base.ToolshopBaseTest;
import models.UserData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.toolshop.ToolshopAccountPage;
import pages.toolshop.ToolshopHomePage;
import pages.toolshop.ToolshopLoginPage;
import utils.TestDataUtil;

public class RegisterTest extends ToolshopBaseTest {

    @Test(groups = {"ui", "smoke"})
    public void verifyUserCanRegisterAndLogin() {
        UserData user = TestDataUtil.newUser();

        ToolshopLoginPage loginPage = new ToolshopHomePage(driver)
                .goToLoginPage()
                .goToRegisterPage()
                .register(user);

        Assert.assertTrue(loginPage.getCurrentUrl().contains("/auth/login"),
                "Uğurlu qeydiyyatdan sonra giriş səhifəsi açılmalıdır");

        ToolshopAccountPage accountPage = loginPage.loginAs(user.getEmail(), user.getPassword());

        Assert.assertEquals(accountPage.getUserName(), user.getFullName(),
                "Menyuda yeni qeydiyyatdan keçən istifadəçinin adı göstərilməlidir");
    }
}
