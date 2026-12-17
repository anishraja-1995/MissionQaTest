package mission.steps.api;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import mission.jsonToPojo.UserData;
import mission.tasks.api.CreateUser;
import mission.tasks.api.GetUsers;
import mission.tasks.api.LoginUser;
import mission.utils.ScenarioContext;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import java.util.*;

import static org.testng.AssertJUnit.assertEquals;


public class APIStepDefinition {

    private final ScenarioContext context;

    public APIStepDefinition(ScenarioContext context) {
        this.context = context;
    }

    private static final Logger logger =
            LogManager.getLogger(Log.class);

    @Given("I get the default list of users from Page {int}")
    public void iGetTheDefaultListOfUsers(int page) {

         Response response = GetUsers.withPageNo(page);
         context.setResponse(response);

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Expected status code 200 but received a different status code"
        );


          JsonObject json = JsonParser.parseString(
                response.asString()).getAsJsonObject();

          context.setJson(json);

        int totalUsers = json.get("total").getAsInt();

        int totalPages = json.get("total_pages").getAsInt();

        List<Integer> userIds = GetUsers.extractUserIds(json);

        logger.info("Total Users: " + totalUsers);
        logger.info("Total Pages: " + totalPages);
        logger.info("Total User Ids: " + userIds);

    }

    @When("I get the list of all users within every page")
    public void iGetTheListOfAllUsers() {

        List<String> userNames = new ArrayList<>();
        Response response = GetUsers.fromPage();

        context.setResponse(response);

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Expected status code 200 but received a different status code"
        );

        JsonObject json = JsonParser.parseString(
                response.asString()).getAsJsonObject();

        context.setJson(json);

        int totalPages = json.get("total_pages").getAsInt();

        if(totalPages >= 1 ){
            for(int i = 1; i<=totalPages; i++){
                response =  GetUsers.withPageNo(i);
                json = JsonParser.parseString(
                        response.asString()).getAsJsonObject();

                userNames.addAll(GetUsers.extractUserNames(json));

            }
            logger.info("Total User Name: " + userNames);
        }

    }

    @Then("I should see total users count equals the number of user ids")
    public void iShouldMatchTotalCount() {

       Response response = GetUsers.fromPage();
       context.setResponse(response);

        JsonObject json = JsonParser.parseString(
                response.asString()).getAsJsonObject();
        context.setJson(json);

        int totalUsers = json.get("total").getAsInt();
        int totalPages = json.get("total_pages").getAsInt();

        List<Integer> userIds = new ArrayList<>();

        if(totalPages >= 1 ){
            for(int i = 1; i<=totalPages; i++){
                response =  GetUsers.withPageNo(i);
                json = JsonParser.parseString(
                        response.asString()).getAsJsonObject();

                userIds.addAll(GetUsers.extractUserIds(json));

            }
            logger.info("Total User Ids: " + userIds);
        }

        int userCount = userIds.size();

        assertEquals(totalUsers, userCount);

        Assert.assertEquals(
                totalUsers,
                userCount,
                "User Id Count Mismatch"
        );

        logger.info("Total User count is: " + totalUsers + "and No. of user ids are " + userCount);

    }

    @Given("I make a search for user {int}")
    public void iMakeASearchForUser(int userId) {

        Response response = GetUsers.getUserById(userId);
        context.setResponse(response);
        Gson gson = new Gson();

        JsonObject  json = JsonParser.parseString(
                response.asString()).getAsJsonObject();

        JsonObject dataObject = json.getAsJsonObject("data");
        UserData data = gson.fromJson(dataObject, UserData.class);
        context.setData(data);


    }

    @Then("I should see the following user data")
    public void IShouldSeeFollowingUserData(DataTable dataTable) {

        Response response = context.getResponse();

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Expected status code 200 but received a different status code"
        );

        List<Map<String, String>> expectedUser =
                dataTable.asMaps(String.class, String.class);

        UserData data = context.getData();

        String actualFirstName = data.getFirstName();
        String actualLastName = data.getEmail();


        Assert.assertEquals(actualFirstName, expectedUser.get(0).get("first_name"), "UserName doesn't match with records");
        Assert.assertEquals(actualLastName, expectedUser.get(0).get("email"), "Email doesn't match with records");

    }

    @Then("I receive error code {int} in response")
    public void iReceiveErrorCodeInResponse(int expectedResponseCode) {

           Response response = context.getResponse();
           Assert.assertEquals(response.getStatusCode(), expectedResponseCode);
           logger.info("The Status Code is : " + response.getStatusCode());
    }

    @Given("I create a user with following {string} {string}")
    public void iCreateUserWithFollowing(String sUsername, String sJob) {

        Response response = CreateUser.createUser(sUsername, sJob);
        context.setResponse(response);
        Assert.assertEquals(
                response.getStatusCode(),
                201,
                "Expected Status code as 210 but found" + response.getStatusCode()
        );
    }

    @Then("response should contain the following data")
    public void iReceiveErrorCodeInResponse(DataTable dataTable) {

        List<Map<String, String>> expectedData = dataTable.asMaps();
        String name = expectedData.get(0).get("name");
        String job = expectedData.get(0).get("job");

        Response response = context.getResponse();
        JsonPath jsonPath = response.jsonPath();

        for (String field : expectedData.get(0).keySet()) {

            Assert.assertTrue(
                    jsonPath.get(field) != null,
                    "Response does not contain field: " + field
            );
        }
        Assert.assertEquals(jsonPath.getString("name"), name);
        Assert.assertEquals(jsonPath.getString("job"), job);

        Assert.assertNotNull(jsonPath.getString("id"));
        Assert.assertNotNull(jsonPath.getString("createdAt"));

    }

    @Given("I login with the following data")
    public void iLoginWithFollowingData(DataTable dataTable) {

        List<Map<String, String>> loginData = dataTable.asMaps();
        String email = loginData.get(0).get("Email");
        String password = loginData.get(0).get("Password");
        Response response = LoginUser.login(email, password);
        context.setResponse(response);
    }

    @Given("I wait for the user list to load")
    public void iWaitForUserListToLoad() {

        Response response = GetUsers.getUsersWithDelay();
        context.setResponse(response);

        Assert.assertTrue(
                response.time()>=3000,
                "Response time is Delayed"
        );
    }

    @Then("I should see that every user has a unique id")
    public void iShouldSeeThatEveryUserHasAUniqueID() {
        // Please not that we need to check all values are unique in the list.

        Response response = context.getResponse();

        List<Integer> userIds =
                response.jsonPath().getList("data.id", Integer.class);

        Assert.assertNotNull(userIds, "User ID list is null");

        Set<Integer> uniqueIds = new HashSet<>(userIds);

        Assert.assertEquals(
                uniqueIds.size(),
                userIds.size(),
                "Duplicate user IDs found!"
        );
    }

    @Then("I should get a response code of {int}")
    public void iShouldGetAResponseCodeOf(int expectedResponseCode) {
        Response response = context.getResponse();
        int actualStatusCode = response.getStatusCode();
        Assert.assertEquals(actualStatusCode, expectedResponseCode, "Expected Status code Mismatch");
    }

    @And("I should see the following response message:")
    public void iShouldSeeTheFollowingResponseMessage(DataTable dataTable) {

        Response response = context.getResponse();
        Map<String, String> expectedData = dataTable.asMap();
        String expectedError = expectedData.get("error");

        String actualError = response.jsonPath().getString("error");

        Assert.assertEquals(actualError, expectedError,
                "Error message validation failed");
    }
}
