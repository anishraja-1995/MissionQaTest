
package mission.tasks.API;

import Utilities.ClientApi;
import Utilities.JsonUtils;
import Utilities.SpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import mission.jsonToPojo.CreateUserData;

import static io.restassured.RestAssured.given;

public class CreateUser extends ClientApi{

    public CreateUser(RequestSpecification requestSpec) {
        super(requestSpec);
    }

    public static Response createUser(String userName, String job) {

        String requestBody =
                JsonUtils.readJsonFile("TestData/createUser.json");

        CreateUserData data = new CreateUserData();

        data.setName(userName);
        data.setJob(job);

         return new ClientApi(SpecBuilder.getRequestSpec())
                 .post("/api/users", data);

    }
}
