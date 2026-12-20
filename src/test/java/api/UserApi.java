package api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.UserData;
import utils.TestDataUtil;
import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserApi {

    private static final String DATE_OF_BIRTH = "1990-01-15";
    private static final String PHONE = "0501234567";

    private final RequestSpecification spec;

    public UserApi(RequestSpecification spec) {
        this.spec = spec;
    }

    public Response register(UserData user) {
        return given().spec(spec).body(buildRegisterBody(user)).post("/users/register");
    }

    public UserData createUser() {
        UserData user = TestDataUtil.newUser();
        Response response = register(user);
        if (response.statusCode() != 201) {
            throw new IllegalStateException("Test user could not be created. Status: "
                    + response.statusCode() + ", body: " + response.asString());
        }
        return user;
    }

    public Response login(String email, String password) {
        Map<String, Object> body = new HashMap<>();
        body.put("email", email);
        body.put("password", password);
        return given().spec(spec).body(body).post("/users/login");
    }

    public String loginAndGetToken(String email, String password) {
        return login(email, password).jsonPath().getString("access_token");
    }

    public Response deleteUser(String userId, String token) {
        return given().spec(spec)
                .header("Authorization", "Bearer " + token)
                .delete("/users/{userId}", userId);
    }

    private Map<String, Object> buildRegisterBody(UserData user) {
        Map<String, Object> address = new HashMap<>();
        address.put("street", "Test Street 1");
        address.put("house_number", "10");
        address.put("city", "Tirana");
        address.put("state", "Tirana");
        address.put("country", "AL");
        address.put("postal_code", "1000");

        Map<String, Object> body = new HashMap<>();
        body.put("first_name", user.getFirstName());
        body.put("last_name", user.getLastName());
        body.put("address", address);
        body.put("phone", PHONE);
        body.put("dob", DATE_OF_BIRTH);
        body.put("email", user.getEmail());
        body.put("password", user.getPassword());
        return body;
    }
}
