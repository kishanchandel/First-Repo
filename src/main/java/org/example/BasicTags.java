//package org.example;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import java.sql.Driver;
//
//public class BasicTags {
//    public static void main(String[] args) throws InterruptedException{
//        ChromeDriver driver = new ChromeDriver();
//        driver.get("file:///C:/Users/2478732/Documents/practice.html");
//        try{
//            driver.findElement(By.id("userId"))
//                    .sendKeys("kishan");
//            System.out.println("UserId Found");
//            driver.findElement(By.xpath("//id[text()='pass']"));
//            System.out.println();
//        }catch (InterruptedException e){
//            e.printStackTrace();
//        }finally {
//            if(driver!=null){
//                driver.quit();
//            }
//        }
//    }
//}
