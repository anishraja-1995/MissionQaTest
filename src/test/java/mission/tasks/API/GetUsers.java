package mission.Tasks.API;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import io.cucumber.java.it.Data;
import io.restassured.builder.ResponseBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import mission.JsonToPojo.UserData;
import mission.LoadProp;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class GetUsers {


    public static Response withPageNo(int page) {

        return given()
                .baseUri(LoadProp.getProperty("base.url"))
                .queryParam("page", page)
                .header("Accept", "application/json")
                .when()
                .get("/api/users")
                .then()
                .extract()
                .response();
    }

    public static Response fromPage() {

        return given()
                .baseUri(LoadProp.getProperty("base.url"))
                .header("Accept", "application/json")
                .when()
                .get("/api/users")
                .then()
                .extract()
                .response();
    }




    public static List<Integer> extractUserIds(JsonObject json) {

        List<Integer> userIds = new ArrayList<>();

        JsonArray data = json.getAsJsonArray("data");

        if(json == null || !json.has("data")){
            return userIds;
        }
        for (int i = 0; i < data.size(); i++) {

            int id = data.get(i)
                    .getAsJsonObject()
                    .get("id")
                    .getAsInt();

            userIds.add(id);
        }
        return userIds;
    }

    public static List<String> extractUserNames(JsonObject json) {

        List<String> userName = new ArrayList<>();

        JsonArray data = json.getAsJsonArray("data");

        if(json == null || !json.has("data")){
            return userName;
        }
        for (int i = 0; i < data.size(); i++) {

            String name = data.get(i)
                    .getAsJsonObject()
                    .get("first_name")
                    .getAsString();

            userName.add(name);
        }
        return userName;
    }

    public static ArrayList<UserData>  extractDesiredUserDetails(JsonObject json) {

        List<String> userName = new ArrayList<>();
        JsonArray data = json.getAsJsonArray("data");
        Gson gson = new Gson();
        Type listType = new TypeToken<ArrayList<UserData>>() {}.getType();
        ArrayList<UserData> userList = gson.fromJson(data, listType);
        return userList;
    }


    public static UserData getUserById(int userId) {

        Response response = GetUsers.fromPage();

        JsonObject json = JsonParser.parseString(
                response.asString()).getAsJsonObject();

        int totalPages = json.get("total_pages").getAsInt();

        Gson gson = new Gson();

        for (int page = 1; page <= totalPages; page++) {

            response = GetUsers.withPageNo(page);

            json = JsonParser.parseString(
                    response.asString()).getAsJsonObject();

            JsonArray dataArray = json.getAsJsonArray("data");

            for (JsonElement element : dataArray) {

                JsonObject userObject = element.getAsJsonObject();

                int id = userObject.get("id").getAsInt();

                if (id == userId) {

                    return gson.fromJson(userObject, UserData.class);
                }
            }
        }

        return null;
    }


    public static Response getUserByIdWithResponse(int userId) {

        Response response = GetUsers.fromPage();

        JsonObject json = JsonParser.parseString(
                response.asString()
        ).getAsJsonObject();

        // Check whether total_pages exists and is not null
        if (!json.has("total_pages") || json.get("total_pages").isJsonNull()) {
            return response;
        }

        int totalPages = json.get("total_pages").getAsInt();

        for (int page = 1; page <= totalPages; page++) {

            if (page > 1) {
                response = GetUsers.withPageNo(page);

                json = JsonParser.parseString(
                        response.asString()
                ).getAsJsonObject();
            }

            // Check whether data exists
            if (!json.has("data") || json.get("data").isJsonNull()) {
                return response;
            }

            JsonArray dataArray = json.getAsJsonArray("data");

            for (JsonElement element : dataArray) {

                JsonObject userObject = element.getAsJsonObject();

                if (userObject.has("id")
                        && !userObject.get("id").isJsonNull()
                        && userObject.get("id").getAsInt() == userId) {

                    return new ResponseBuilder()
                            .setStatusCode(response.statusCode())
                            .setBody(userObject.toString())
                            .setContentType("application/json")
                            .build();
                }
            }
        }

        return response;
    }


    public static Response getUsersWithDelay() {

        RestAssuredConfig config = RestAssuredConfig.config()
                .httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.socket.timeout", 10000)
                        .setParam("http.connection.timeout", 10000));

        return given()
                .baseUri(LoadProp.getProperty("base.url"))
                .config(config)
                .header("Accept", "application/json")
                .queryParam("delay", 3)
                .when()
                .get("/api/users")
                .then()
                .extract()
                .response();
    }


}