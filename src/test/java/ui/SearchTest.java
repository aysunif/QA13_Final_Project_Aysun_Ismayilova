package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.SearchResultsPage;

import java.util.List;

public class SearchTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void verifySearchResultsContainKeyword() {
        SearchResultsPage results = new HomePage(driver)
                .closePopupIfPresent()
                .searchFor("samsung");

        List<String> names = results.getProductNames();

        Assert.assertFalse(names.isEmpty(), "Axtarış nəticəsi boş olmamalıdır");
        Assert.assertTrue(results.getCurrentUrl().contains("q=samsung"),
                "Ünvanda axtarış sözü olmalıdır");

        SoftAssert softAssert = new SoftAssert();
        for (String name : names) {
            softAssert.assertTrue(name.toLowerCase().contains("samsung"),
                    "Məhsulun adında 'samsung' yoxdur: " + name);
        }
        softAssert.assertAll();
    }
}
