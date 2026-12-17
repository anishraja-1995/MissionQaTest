
package mission.Tasks.API;

import Utilities.JsonUtils;
import io.restassured.response.Response;
import mission.JsonToPojo.CreateUserData;
import mission.JsonToPojo.LoginUserData;

import static io.restassured.RestAssured.given;

public class LoginUser {

    public static Response login(String email, String password) {

        String requestBody =
                JsonUtils.readJsonFile("TestData/loginData.json");

        LoginUserData data = new LoginUserData();

        data.setEmail(email);
        data.setPassword(password);



        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/users");
        return response;
    }
}
