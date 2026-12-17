
package mission.tasks.API;

import Utilities.ClientApi;
import Utilities.JsonUtils;
import Utilities.SpecBuilder;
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
