package api;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import utils.TestDataUtil;

import java.util.HashMap;
import java.util.Map;
import models.UserData;
import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class UserApiTest extends BaseApiTest {

    @Test(groups = {"api", "smoke"}, description = "Valid credentials return a bearer token")
    public void verifyLoginWithValidCredentials() {
        UserData user = userApi.createUser();

        Response response = userApi.login(user.getEmail(), user.getPassword());

        assertEquals(response.statusCode(), 200, "POST /users/login status code");
        assertFalse(response.jsonPath().getString("access_token").isBlank(), "access_token must not be blank");
        assertTrue(response.jsonPath().getString("token_type").equalsIgnoreCase("Bearer"),
                "token_type must be Bearer (case-insensitive)");
    }

    @Test(groups = {"api", "regression"}, description = "Unknown user cannot login")
    public void verifyLoginWithUnknownUserReturns401() {
        Response response = userApi.login(TestDataUtil.uniqueEmail(), "WrongPass1!");

        assertEquals(response.statusCode(), 401, "Unknown user must get 401");
    }

    @Test(groups = {"api", "regression"}, description = "Register without required fields is rejected")
    public void verifyRegisterWithEmptyBodyReturns422() {
        Map<String, Object> emptyBody = new HashMap<>();

        Response response = given().spec(spec).body(emptyBody).post("/users/register");

        assertEquals(response.statusCode(), 422, "Empty registration must return 422");
    }

    @Test(groups = {"api", "regression"}, description = "Delete user without token is unauthorized")
    public void verifyDeleteUserWithoutTokenReturns401() {
        Response response = given().spec(spec).delete("/users/{userId}", "00000000000000000000000000");

        assertEquals(response.statusCode(), 401, "DELETE without token must return 401");
    }
}