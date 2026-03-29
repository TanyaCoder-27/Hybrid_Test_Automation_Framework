package builder;

import java.util.HashMap;
import java.util.Map;

import utils.TestDataFactory;
import utils.TestDataManager;

public class RequestBuilder {

    // ===================== PRODUCT =====================

    public static Map<String, String> searchProduct(String productName) {

        Map<String, String> body = new HashMap<>();
        body.put("search_product", productName);

        return body;
    }

    // ===================== USER =====================

    public static Map<String, String> createUserPayload() {

        // ✅ Generate dynamic user data
        Map<String, String> body = TestDataFactory.generateUserData();

        // ✅ Store in ThreadLocal (parallel-safe)
        TestDataManager.setEmail(body.get("email"));
        TestDataManager.setPassword(body.get("password"));

        return body;
    }

    public static Map<String, String> updateUserPayload() {

        // ✅ Generate fresh dynamic data for update fields
        Map<String, String> updatedData = TestDataFactory.generateUserData();

        Map<String, String> body = new HashMap<>();

        // ✅ Use SAME user (critical for update)
        body.put("email", TestDataManager.getEmail());
        body.put("password", TestDataManager.getPassword());

        // ✅ Update with NEW dynamic values
        body.put("name", updatedData.get("name"));
        body.put("title", updatedData.get("title"));
        body.put("firstname", updatedData.get("firstname"));
        body.put("lastname", updatedData.get("lastname"));

        return body;
    }

    public static Map<String, String> deleteUserPayload() {

        Map<String, String> body = new HashMap<>();

        // ✅ Use stored user credentials
        body.put("email", TestDataManager.getEmail());
        body.put("password", TestDataManager.getPassword());

        return body;
    }
}



/*
“We used a RequestBuilder layer to centralize payload creation. 
It integrates with a TestDataFactory for dynamic data and a ThreadLocal-based TestDataManager to maintain test data consistency across API operations like create, update, and delete.”
*/