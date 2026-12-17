
package mission.utils;

import io.restassured.response.Response;
import com.google.gson.JsonObject;
import mission.jsonToPojo.UserData;

public class ScenarioContext {

    private Response response;
    private JsonObject json;
    private UserData data;

    public Response getResponse() {
        return response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }

    public JsonObject getJson() {
        return json;
    }

    public void setJson(JsonObject json) {
        this.json = json;
    }

    public UserData getData() {
        return data;
    }

    public void setData(UserData data) {
        this.data = data;
    }
}
