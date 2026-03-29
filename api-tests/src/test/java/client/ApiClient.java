package client;

import com.framework.common.utils.ConfigReader;
import java.util.Map;
import io.restassured.RestAssured;
import io.restassured.response.Response;
public class ApiClient {
	//TC1
    public static Response get(String endpoint) {
        return RestAssured
                .given()
                .baseUri(ConfigReader.get("base.url"))
                .when()
                .get(endpoint);
    }
    //TC2
    public static Response post(String endpoint, Object body) {
        return RestAssured
                .given()
                .baseUri(ConfigReader.get("base.url"))
                .contentType("application/x-www-form-urlencoded")
                .formParams((Map<String, String>) body)
                .when()
                .post(endpoint);
    }
    //TC3
    public static Response postJson(String endpoint, Object body) {
        return RestAssured
                .given()
                .baseUri(ConfigReader.get("base.url"))
                .contentType("application/json")
                .body(body)
                .when()
                .post(endpoint);
    }
    //TC5 Update user details using PUT method
    public static Response put(String endpoint, Object body) {
        return RestAssured
                .given()
                .baseUri(ConfigReader.get("base.url"))
                .contentType("application/x-www-form-urlencoded")
                .formParams((Map<String, String>) body)
                .when()
                .put(endpoint);
    }
    //TC4 Delete user using DELETE method
    public static Response delete(String endpoint, Object body) {
        return RestAssured
                .given()
                .baseUri(ConfigReader.get("base.url"))
                .contentType("application/x-www-form-urlencoded")
                .formParams((Map<String, String>) body)
                .when()
                .delete(endpoint);
    }
}