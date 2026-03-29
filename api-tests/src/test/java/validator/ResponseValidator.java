
package validator;

import io.restassured.response.Response;
import org.testng.Assert;

import java.util.List;
import io.restassured.module.jsv.JsonSchemaValidator;
import java.io.File;
public class ResponseValidator {

    public static void validateStatusCode(Response response, int expectedStatus) {
        Assert.assertEquals(response.getStatusCode(), expectedStatus,
                "Status code mismatch");
    }

    public static void validateProductSearch(Response response, String keyword) {

        List<String> productNames = response.jsonPath().getList("products.name");

        boolean matchFound = productNames.stream()
                .anyMatch(name -> name.toLowerCase().contains(keyword.toLowerCase()));

        Assert.assertTrue(matchFound, "No matching product found in response");
    }

    public static void validateSchema(Response response, String schemaPath) {
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchema(new File(schemaPath)));
    }
    
    public static void validateResponseCode(Response response, int expectedCode) {
        int actualCode = response.jsonPath().getInt("responseCode");

        Assert.assertEquals(actualCode, expectedCode,
                "Response code mismatch in body");
    }
}