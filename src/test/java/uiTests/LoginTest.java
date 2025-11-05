package com.ecommerce.qa.uiTests;

import com.ecommerce.qa.utils.JsonDataReader;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;

public class LoginTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() throws IOException {
        JsonNode usersNode = JsonDataReader.getTestData("testdata.json", "users");
        Object[][] data = new Object[usersNode.size()][3];
        for (int i = 0; i < usersNode.size(); i++) {
            JsonNode user = usersNode.get(i);
            data[i][0] = user.get("username").asText();
            data[i][1] = user.get("password").asText();
            data[i][2] = user.get("expectedMessage").asText();
        }
        return data;
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, String expectedMessage) {
        System.out.println("Testing login with username: " + username + ", password: " + password + ", expected message: " + expectedMessage);
        // Here you would add your Selenium WebDriver code to perform the login
        // and assert the expected message.
        // For now, we'll just print the data.
    }
}