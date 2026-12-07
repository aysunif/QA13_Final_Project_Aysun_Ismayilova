package ui;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void verifyHomePageOpens() {
        wait.until(ExpectedConditions.urlContains("irshad.az"));

        Assert.assertTrue(driver.getCurrentUrl().contains("irshad.az"),
                "Ana səhifənin ünvanı irshad.az olmalıdır");
        Assert.assertFalse(driver.getTitle().isBlank(),
                "Səhifənin başlığı boş olmamalıdır");
    }
}
