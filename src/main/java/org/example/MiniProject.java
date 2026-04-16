package org.example;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import org.openqa.selenium.By;

import java.time.Duration;

public class MiniProject {

static WebDriver driver;
    static WebDriverWait wait;

   public static void main(String[] args){
       driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       wait = new WebDriverWait(driver, Duration.ofSeconds(15));

       // ── 1. Login ───────────────────────────────────────────────────────────
       driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

       sendKeys(By.name("username"), "Admin");
       sendKeys(By.name("password"), "admin123");
       click(By.cssSelector("button[type='submit']"));

       waitForURL("dashboard");
       System.out.println("✔ Logged in successfully");
   }
    static void sendKeys(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(text);
    }

    static void click(By locator) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        el.click();
    }

    static void waitForURL(String urlFragment) {
        wait.until(ExpectedConditions.urlContains(urlFragment));
    }
}
