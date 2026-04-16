package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/nested_frames");

        driver.switchTo().frame("frame-top");
        System.out.println(" Switched to frame by Name");

        driver.switchTo().frame("frame-middle");
        System.out.println(" Switched to nested frame");

        String text = driver.findElement(By.id("content")).getText();
        System.out.println(" Text inside frame: " + text);

        driver.switchTo().parentFrame();
        System.out.println(" Switched to parent frame");

        driver.switchTo().defaultContent();
        System.out.println(" Switched back to main page");

        driver.switchTo().frame(0);
        System.out.println(" Switched to frame by Index 0");

        driver.switchTo().defaultContent();

        driver.quit();

    }
}