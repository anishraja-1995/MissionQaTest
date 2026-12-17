
package mission.tasks.api;

import utilities.ClientApi;
import utilities.JsonUtils;
import utilities.SpecBuilder;
import io.restassured.response.Response;
import mission.jsonToPojo.LoginUserData;

import static io.restassured.RestAssured.given;

public class LoginUser {

    public static Response login(String email, String password) {

        String requestBody =
                JsonUtils.readJsonFile("TestData/loginData.json");

        LoginUserData data = new LoginUserData();

        data.setEmail(email);
        data.setPassword(password);

        return new ClientApi(SpecBuilder.getRequestSpec())
                .post("/api/login", data);

    }
}
