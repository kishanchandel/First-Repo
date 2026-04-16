package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);          // Create Page Object
        // Valid credentials for the demo site
        loginPage.login("tomsmith", "SuperSecretPassword!");  // Call login method
        System.out.println("Login test executed successfully");
    }
}
