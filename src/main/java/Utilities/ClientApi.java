
package Utilities;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class ClientApi {

    private RequestSpecification requestSpec;

    public ClientApi(RequestSpecification requestSpec) {
        this.requestSpec = requestSpec;
    }

    // GET
    public Response get(String endpoint) {

        return given()
                .spec(requestSpec)
                .when()
                .get(endpoint);
    }

    // POST
    public Response post(String endpoint, Object body) {

        return given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post(endpoint);
    }

    // PUT
    public Response put(String endpoint, Object body) {

        return given()
                .spec(requestSpec)
                .body(body)
                .when()
                .put(endpoint);
    }

    // PATCH
    public Response patch(String endpoint, Object body) {

        return given()
                .spec(requestSpec)
                .body(body)
                .when()
                .patch(endpoint);
    }

    // DELETE
    public Response delete(String endpoint) {

        return given()
                .spec(requestSpec)
                .when()
                .delete(endpoint);
    }
}
