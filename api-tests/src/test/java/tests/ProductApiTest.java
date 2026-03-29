package tests;

import java.util.Map;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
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
@Feature("Product Management")
public class ProductApiTest {

    private static final Logger log = LoggerUtil.getLogger(ProductApiTest.class);

    @Test
    @Story("Get All Products")
    @Description("Verify that all products can be retrieved successfully")
    public void getAllProductsTest() {

        Allure.step("Retrieving all products via API");

        Response response = ApiClient.get("/api/productsList");

        log.info("Response: {}", response.asPrettyString());
        AllureUtil.attachResponse(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);
        //Failure scenario to validate schema validation and allure attachment on failure:
        //Assert.assertEquals(response.getStatusCode(), 500);
        ResponseValidator.validateSchema(
                response,
                "src/test/resources/schemas/productsSchema.json"
        );
    }

    @Test
    @Story("Search Product")
    @Description("Verify that product search functionality works correctly")
    public void searchProductTest() {

        Allure.step("Searching for products via API");

        Map<String, String> body = RequestBuilder.searchProduct("top");

        Response response = ApiClient.post("/api/searchProduct", body);

        log.info("Response: {}", response.asPrettyString());
        AllureUtil.attachResponse(response.asPrettyString());

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateProductSearch(response, "top");

        ResponseValidator.validateSchema(
                response,
                "src/test/resources/schemas/productsSchema.json"
        );
    }
}