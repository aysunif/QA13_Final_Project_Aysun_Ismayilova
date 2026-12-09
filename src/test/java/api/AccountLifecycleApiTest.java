package api;

import io.restassured.response.Response;
import models.UserData;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.TestDataUtil;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNull;

public class AccountLifecycleApiTest extends BaseApiTest {

    private final UserData user = TestDataUtil.newUser();
    private String userId;

    @Test(priority = 1, groups = {"api", "regression"}, description = "Create a new account")
    public void registerNewUser() {
        Response response = userApi.register(user);

        assertEquals(response.statusCode(), 201, "POST /users/register status code: " + response.asString());

        userId = response.jsonPath().getString("id");

        SoftAssert soft = new SoftAssert();
        soft.assertNotNull(userId, "created user id");
        soft.assertEquals(response.jsonPath().getString("email"), user.getEmail(), "email");
        soft.assertEquals(response.jsonPath().getString("first_name"), user.getFirstName(), "first_name");
        soft.assertEquals(response.jsonPath().getString("last_name"), user.getLastName(), "last_name");
        soft.assertNull(response.jsonPath().get("password"), "password must not be returned");
        soft.assertAll();
    }

    @Test(priority = 2, dependsOnMethods = "registerNewUser", groups = {"api", "regression"},
            description = "Login with the newly created account")
    public void loginWithNewUser() {
        Response response = userApi.login(user.getEmail(), user.getPassword());

        assertEquals(response.statusCode(), 200, "Login of new user status code");
        assertFalse(response.jsonPath().getString("access_token").isBlank(), "access_token must not be blank");
    }

    @Test(priority = 3, dependsOnMethods = "loginWithNewUser", groups = {"api", "regression"},
            description = "Admin deletes the created account")
    public void deleteCreatedUserAsAdmin() {
        String adminToken = userApi.loginAndGetToken(TestDataUtil.ADMIN_EMAIL, TestDataUtil.ADMIN_PASSWORD);
        assertFalse(adminToken == null || adminToken.isBlank(), "Admin login must return a token");

        Response response = userApi.deleteUser(userId, adminToken);

        assertEquals(response.statusCode(), 204, "DELETE /users/{id} status code");
    }

    @Test(priority = 4, dependsOnMethods = "deleteCreatedUserAsAdmin", groups = {"api", "regression"},
            description = "Deleted account cannot login anymore")
    public void loginAfterDeletionFails() {
        Response response = userApi.login(user.getEmail(), user.getPassword());

        assertEquals(response.statusCode(), 401, "Deleted user must get 401");
    }
}
