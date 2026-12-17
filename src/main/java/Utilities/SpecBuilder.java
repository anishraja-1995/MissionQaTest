
package Utilities;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import io.restassured.http.ContentType;

import mission.LoadProp;


import static io.restassured.path.json.JsonPath.config;

public class SpecBuilder {

    public static RequestSpecification getRequestSpec() {

        return new RequestSpecBuilder()
                .setBaseUri(LoadProp.getProperty("base.url"))
                .addHeader("x-api-key", "REQRES_API_KEY")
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
