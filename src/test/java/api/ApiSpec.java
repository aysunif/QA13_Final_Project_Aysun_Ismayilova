package api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import utils.Urls;

public final class ApiSpec {

    private ApiSpec() {
    }

    public static RequestSpecification create() {
        return new RequestSpecBuilder()
                .setBaseUri(Urls.API)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.URI)
                .build();
    }
}
