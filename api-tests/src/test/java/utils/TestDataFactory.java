package utils;

import java.util.HashMap;
import java.util.Map;

public class TestDataFactory {

    public static Map<String, String> generateUserData() {

        Map<String, String> data = new HashMap<>();

        String timestamp = String.valueOf(System.currentTimeMillis());
        String password = "Pass@" + timestamp;  // ✅ dynamic password

        data.put("name", "User_" + timestamp);
        data.put("email", "user" + timestamp + "@mail.com");
        data.put("password", password);

        data.put("title", "Mr");
        data.put("birth_date", "10");
        data.put("birth_month", "May");
        data.put("birth_year", "1995");
        data.put("firstname", "Auto");
        data.put("lastname", "User");
        data.put("company", "Automation");
        data.put("address1", "India");
        data.put("country", "India");
        data.put("zipcode", "500001");
        data.put("state", "Telangana");
        data.put("city", "Hyderabad");
        data.put("mobile_number", "9" + timestamp.substring(0, 9));

        return data;
    }
}