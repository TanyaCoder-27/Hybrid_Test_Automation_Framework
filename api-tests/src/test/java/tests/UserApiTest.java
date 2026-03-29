package tests;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.framework.common.utils.LoggerUtil;

import builder.RequestBuilder;
import client.ApiClient;
import io.qameta.allure.*;
import io.restassured.response.Response;
import utils.AllureUtil;
import utils.TestListener;
import validator.ResponseValidator;

@Listeners(TestListener.class)

@Epic("API Automation")
@Feature("User Management")
public class UserApiTest {

    private static final Logger log = LoggerUtil.getLogger(UserApiTest.class);

    @Test
    @Story("Create User")
    @Description("Verify that user can be created successfully")
    public void createUserTest() {

        Allure.step("Creating user via API");

        Map<String, String> body = RequestBuilder.createUserPayload();

        Response response = ApiClient.post("/api/createAccount", body);

        log.info("Response: {}", response.asPrettyString());
        AllureUtil.attachResponse(response.asPrettyString());

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseCode(response, 201);
        
        ResponseValidator.validateSchema(
        	    response,
        	    "src/test/resources/schemas/userSchema.json"
        	);
    }

    @Test(dependsOnMethods = "createUserTest")
    @Story("Update User")
    @Description("Verify that user can be updated successfully")
    public void updateUserTest() {

        Allure.step("Updating user via API");

        Map<String, String> body = RequestBuilder.updateUserPayload();

        Response response = ApiClient.put("/api/updateAccount", body);

        log.info("Response: {}", response.asPrettyString());
        AllureUtil.attachResponse(response.asPrettyString());

        ResponseValidator.validateStatusCode(response, 200);
        
        ResponseValidator.validateSchema(
        	    response,
        	    "src/test/resources/schemas/userSchema.json"
        	);
    }

    @Test(dependsOnMethods = "updateUserTest")
    @Story("Delete User")
    @Description("Verify that user can be deleted successfully")
    public void deleteUserTest() {

        Allure.step("Deleting user via API");

        Map<String, String> body = RequestBuilder.deleteUserPayload();

        Response response = ApiClient.delete("/api/deleteAccount", body);

        log.info("Response: {}", response.asPrettyString());
        AllureUtil.attachResponse(response.asPrettyString());

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseCode(response, 200);
        
        ResponseValidator.validateSchema(
        	    response,
        	    "src/test/resources/schemas/userSchema.json"
        	);
    }

    @Test
    @Story("Create User - Negative")
    @Description("Verify that user creation fails with missing email")
    public void createUserNegativeTest_missingEmail() {

        Allure.step("Creating user with missing email");

        Map<String, String> body = new HashMap<>();
        body.put("name", "Test");
        body.put("password", "12345");

        Response response = ApiClient.post("/api/createAccount", body);

        log.info("Response: {}", response.asPrettyString());
        AllureUtil.attachResponse(response.asPrettyString());

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseCode(response, 400);
        
        ResponseValidator.validateSchema(
        	    response,
        	    "src/test/resources/schemas/userSchema.json"
        	);
    }

    @Test
    @Story("Delete User - Negative")
    @Description("Verify that user deletion fails with invalid credentials")
    public void deleteUserNegativeTest_invalidUser() {

        Allure.step("Deleting invalid user");

        Map<String, String> body = new HashMap<>();
        body.put("email", "fakeuser123@mail.com");
        body.put("password", "wrongpass");

        Response response = ApiClient.delete("/api/deleteAccount", body);

        log.info("Response: {}", response.asPrettyString());
        AllureUtil.attachResponse(response.asPrettyString());

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseCode(response, 404);
        
        ResponseValidator.validateSchema(
        	    response,
        	    "src/test/resources/schemas/userSchema.json"
        	);
    }
}