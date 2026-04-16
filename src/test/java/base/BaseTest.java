package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    public WebDriver driver;  // Shared driver instance (5 usages)

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();          // Launch Chrome browser
        driver.manage().window().maximize();  // Maximize the window
        driver.get("https://the-internet.herokuapp.com/login"); // Open URL
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();  // Close browser after each test
    }
}