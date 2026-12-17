
package utilities;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import io.restassured.http.ContentType;

import mission.LoadProp;

public class SpecBuilder {

    public static RequestSpecification getRequestSpec() {

        return new RequestSpecBuilder()
                .setBaseUri(LoadProp.getProperty("base.url"))
                .addHeader(LoadProp.getProperty("api.key"), LoadProp.getProperty("api.value"))
                .setContentType(ContentType.JSON)
                .log(LogDetail.URI)
                .build();
    }

    public static ResponseSpecification getResponseSpec() {

        return new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .build();
    }
}
