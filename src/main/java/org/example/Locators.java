package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.manage().window().maximize();

        // Username
        WebElement username = driver.findElement(By.name("username"));
        username.sendKeys("Admin");

        // Password
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("admin123");

        // Login button (XPath)
        WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        loginBtn.click();

        // Dashboard heading – validation
        WebElement dashboard = driver.findElement(
                By.xpath("//h6[text()='Dashboard']")
        );

        if (dashboard.isDisplayed()) {
            System.out.println("Login successful");
        }

        driver.quit();
    }
}