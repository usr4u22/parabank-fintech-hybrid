package Base;

import static io.restassured.RestAssured.given;
import java.util.Map;
import Utils.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseService {
    protected static final String BASE_PATH = "/parabank/services/bank";

    protected RequestSpecification getSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("baseUrl"))
                .setAccept(ContentType.JSON)
                .build();
    }

    protected Response get(String endpoint) {
        return given().spec(getSpec()).when().get(endpoint);
    }

    protected Response getWithPathParams(String endpoint, Map<String, ?> pathParams) {
        return given().spec(getSpec()).pathParams(pathParams).when().get(endpoint);
    }

    protected Response post(String endpoint) {
        return given().spec(getSpec()).when().post(endpoint);
    }

    protected Response postWithPathParams(String endpoint, Map<String, ?> pathParams) {
        return given().spec(getSpec()).pathParams(pathParams).when().post(endpoint);
    }

    protected Response postWithQueryParams(String endpoint, Map<String, ?> queryParams) {
        return given().spec(getSpec()).queryParams(queryParams).when().post(endpoint);
    }

    protected Response postWithPathAndQueryParams(String endpoint, Map<String, ?> pathParams, Map<String, ?> queryParams) {
        return given().spec(getSpec()).pathParams(pathParams).queryParams(queryParams).when().post(endpoint);
    }

    protected Response postWithQueryAndBody(String endpoint, Map<String, Object> queryParams, Object payload) {
        return given()
                .spec(getSpec())
                .contentType(ContentType.JSON)
                .queryParams(queryParams)
                .body(payload)
                .when()
                .post(endpoint);
    }
}