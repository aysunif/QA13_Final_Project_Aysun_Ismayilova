package api;

import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ProductApiTest extends BaseApiTest {

    @DataProvider(name = "searchKeywords")
    public Object[][] searchKeywords() {
        return new Object[][]{{"Pliers"}, {"Hammer"}, {"Saw"}};
    }

    @Test(groups = {"api", "smoke"}, description = "GET /products returns the first page of products")
    public void verifyGetProductsReturnsList() {
        Response response = given().spec(spec).get("/products");

        assertEquals(response.statusCode(), 200, "GET /products status code");

        SoftAssert soft = new SoftAssert();
        soft.assertEquals(response.jsonPath().getInt("current_page"), 1, "current_page");
        soft.assertTrue(response.jsonPath().getList("data").size() > 0, "data list must not be empty");
        soft.assertTrue(response.jsonPath().getInt("total") > 0, "total must be positive");
        soft.assertNotNull(response.jsonPath().getString("data[0].id"), "first product id");
        soft.assertTrue(response.jsonPath().getFloat("data[0].price") > 0, "first product price");
        soft.assertAll();
    }

    @Test(groups = {"api", "regression"}, description = "PUT /products is not allowed")
    public void verifyProductsWrongMethodReturns405() {
        Response response = given().spec(spec).put("/products");

        assertEquals(response.statusCode(), 405, "PUT /products must return 405");
    }

    @Test(groups = {"api", "regression"}, description = "POST /products with an empty body is rejected")
    public void verifyCreateProductWithEmptyBodyReturns422() {
        Response response = given().spec(spec).body("{}").post("/products");

        assertEquals(response.statusCode(), 422, "POST /products with empty body must return 422");
    }

    @Test(dataProvider = "searchKeywords", groups = {"api", "smoke"},
            description = "Search returns only products whose name contains the keyword")
    public void verifySearchReturnsMatchingProducts(String keyword) {
        Response response = given().spec(spec).queryParam("q", keyword).get("/products/search");

        assertEquals(response.statusCode(), 200, "GET /products/search status code");

        List<String> names = response.jsonPath().getList("data.name", String.class);
        assertTrue(names.size() > 0, "Search for '" + keyword + "' must return products");

        SoftAssert soft = new SoftAssert();
        for (String name : names) {
            soft.assertTrue(name.toLowerCase().contains(keyword.toLowerCase()),
                    "Product '" + name + "' must contain '" + keyword + "'");
        }
        soft.assertAll();
    }

    @Test(groups = {"api", "regression"}, description = "Search with unknown keyword returns empty result")
    public void verifySearchWithUnknownKeywordReturnsEmptyList() {
        Response response = given().spec(spec).queryParam("q", "zzzqqqxxx").get("/products/search");

        assertEquals(response.statusCode(), 200, "GET /products/search status code");
        assertEquals(response.jsonPath().getList("data").size(), 0, "data must be empty");
    }

    @Test(groups = {"api", "regression"}, description = "Products can be sorted by price ascending")
    public void verifyProductsSortedByPriceAscending() {
        Response response = given().spec(spec).queryParam("sort", "price,asc").get("/products");

        assertEquals(response.statusCode(), 200, "GET /products?sort status code");

        List<Float> prices = response.jsonPath().getList("data.price", Float.class);
        SoftAssert soft = new SoftAssert();
        for (int i = 1; i < prices.size(); i++) {
            soft.assertTrue(prices.get(i - 1) <= prices.get(i),
                    "Price at index " + (i - 1) + " must be <= price at index " + i);
        }
        soft.assertAll();
    }

    @Test(groups = {"api", "regression"}, description = "Pagination returns requested page")
    public void verifyProductsPagination() {
        Response response = given().spec(spec).queryParam("page", 2).get("/products");

        assertEquals(response.statusCode(), 200, "GET /products?page=2 status code");
        assertEquals(response.jsonPath().getInt("current_page"), 2, "current_page");
    }

    @Test(groups = {"api", "regression"}, description = "Unknown product id returns 404")
    public void verifyUnknownProductReturns404() {
        Response response = given().spec(spec).get("/products/{id}", "00000000000000000000000000");

        assertEquals(response.statusCode(), 404, "Unknown product must return 404");
    }
}
