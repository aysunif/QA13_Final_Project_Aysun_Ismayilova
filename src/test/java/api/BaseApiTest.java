package api;

import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

public abstract class BaseApiTest {

    protected RequestSpecification spec;
    protected UserApi userApi;

    @BeforeClass(alwaysRun = true)
    public void setUpApi() {
        spec = ApiSpec.create();
        userApi = new UserApi(spec);
    }
}