package endPoints;

import java.util.Map;
import Base.BaseService;
import io.restassured.response.Response;

public class MiscService extends BaseService {
    public Response login(String username, String password) {
        return getWithPathParams(BASE_PATH + "/login/{username}/{password}", Map.of("username", username, "password", password));
    }
    public Response setParameter(String name, String value) {
        return postWithPathParams(BASE_PATH + "/setParameter/{name}/{value}", Map.of("name", name, "value", value));
    }
    public Response initializeDB() { return post(BASE_PATH + "/initializeDB"); }
    public Response cleanDB() { return post(BASE_PATH + "/cleanDB"); }
    public Response startupJmsListener() { return post(BASE_PATH + "/startupJmsListener"); }
    public Response shutdownJmsListener() { return post(BASE_PATH + "/shutdownJmsListener"); }
}