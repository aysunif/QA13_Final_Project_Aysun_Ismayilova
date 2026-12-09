package api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;
import utils.Urls;

public abstract class BaseApiTest {

    protected RequestSpecification spec;
    protected UserApi userApi;

    @BeforeClass(alwaysRun = true)
    public void setUpApi() {
        spec = new RequestSpecBuilder()
                .setBaseUri(Urls.API)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.URI)
                .build();
        userApi = new UserApi(spec);
    }
}
