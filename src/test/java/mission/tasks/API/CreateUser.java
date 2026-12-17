
package mission.Tasks.API;

import Utilities.JsonUtils;
import io.restassured.response.Response;
import mission.JsonToPojo.CreateUserData;

import static io.restassured.RestAssured.given;

public class CreateUser {

    public static Response createUser(String userName, String job) {

        String requestBody =
                JsonUtils.readJsonFile("TestData/createUser.json");

        CreateUserData data = new CreateUserData();

        data.setName(userName);
        data.setJob(job);



        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/users");

        return response;
    }
}
