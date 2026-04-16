package org.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.io.FileInputStream;
import java.time.Duration;

public class AllInOne {

    static WebDriver driver;
    static WebDriverWait wait;

    public static void main(String[] args) throws InterruptedException {

        // ── Read data from Excel ───────────────────────────────────────────────
        String excelPath   = "C:\\Users\\2478732\\Downloads\\TestData.xlsx";
        String firstName   = "", middleName = "", lastName = "";
        String username    = "", password   = "";
        String nationality = "", gender     = "", marital  = "";

        try (FileInputStream fis = new FileInputStream(excelPath);
             Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet       = wb.getSheet("EmployeeData");
            Row header        = sheet.getRow(0);
            Row data          = sheet.getRow(1);
            DataFormatter fmt = new DataFormatter();

            for (int i = 0; i < header.getLastCellNum(); i++) {
                String col = fmt.formatCellValue(header.getCell(i)).trim();
                String val = fmt.formatCellValue(data.getCell(i)).trim();
                switch (col) {
                    case "FirstName"    : firstName   = val; break;
                    case "MiddleName"   : middleName  = val; break;
                    case "LastName"     : lastName    = val; break;
                    case "Username"     : username    = val; break;
                    case "Password"     : password    = val; break;
                    case "Nationality"  : nationality = val; break;
                    case "Gender"       : gender      = val; break;
                    case "MaritalStatus": marital     = val; break;
                }
            }
            System.out.println(" Excel data loaded");

        } catch (Exception e) {
            System.out.println(" Excel read failed: " + e.getMessage());
            return;
        }

        // ── Generate unique suffix to avoid duplicate username / employee ID ───
        String suffix    = String.valueOf(System.currentTimeMillis() % 10000);
        String uniqUser  = username + suffix;           // e.g. john.doe5341
        String uniqEmpId = ("EMP" + suffix);            // e.g. EMP5341 (7 chars, under 10)

        System.out.println("   Username    : " + uniqUser);
        System.out.println("   Employee ID : " + uniqEmpId);

        // ── Setup Browser ──────────────────────────────────────────────────────
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait   = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            // ── 1. Login ───────────────────────────────────────────────────────
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            sendKeys(By.name("username"), "Admin");
            sendKeys(By.name("password"), "admin123");
            click(By.cssSelector("button[type='submit']"));
            waitForURL("dashboard");
            System.out.println(" Logged in");

            // ── 2. Navigate to Add Employee ────────────────────────────────────
            click(By.xpath("//span[text()='PIM']"));
            click(By.xpath("//a[text()='Add Employee']"));
            waitForURL("addEmployee");
            System.out.println(" Add Employee page opened");

            // ── 3. Enter Name ──────────────────────────────────────────────────
            sendKeys(By.name("firstName"),  firstName);
            sendKeys(By.name("middleName"), middleName);
            sendKeys(By.name("lastName"),   lastName);
            System.out.println(" Name entered");

            // ── 4. Set unique Employee ID ──────────────────────────────────────
            WebElement empIdField = driver.findElement(
                    By.xpath("//label[text()='Employee Id']/ancestor::div[contains(@class,'oxd-input-group')]//input"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].removeAttribute('readonly');", empIdField);
            empIdField.clear();
            empIdField.sendKeys(uniqEmpId);
            System.out.println(" Employee ID set: " + uniqEmpId);

            // ── 5. Enable Create Login Details slider ──────────────────────────
            WebElement slider = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[contains(@class,'user-form-header')]//input[@type='checkbox']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", slider);
            Thread.sleep(1000);
            System.out.println(" Login Details slider enabled");

            // ── 6. Enter Username & Password ───────────────────────────────────
            WebElement unameField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//label[text()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", unameField);
            unameField.clear();
            unameField.sendKeys(uniqUser);

            driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys(password);
            driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys(password);
            System.out.println(" Username & password entered");

            // ── 7. Save Employee ───────────────────────────────────────────────
            click(By.xpath("//button[@type='submit' and normalize-space()='Save']"));
            waitForURL("viewPersonalDetails");
            System.out.println(" Employee saved");

            // ── 8. Go to Employee List ─────────────────────────────────────────
            click(By.xpath("//span[text()='PIM']"));
            click(By.xpath("//a[text()='Employee List']"));
            waitForURL("viewEmployeeList");

            // ── 9. Search and open the employee ───────────────────────────────
            WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@placeholder='Type for hints...']")));
            searchInput.sendKeys(firstName + " " + lastName);
            Thread.sleep(2000);

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@role='option'][1]"))).click();

            click(By.xpath("//button[@type='submit' and normalize-space()='Search']"));
            Thread.sleep(2000);

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='oxd-table-body']//div[@role='row'][1]"))).click();

            waitForURL("viewPersonalDetails");
            System.out.println(" Employee record opened for editing");

            // ── 10. Select Nationality ─────────────────────────────────────────
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 400);");
            Thread.sleep(800);

            WebElement natDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//label[text()='Nationality']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", natDropdown);
            Thread.sleep(500);
            natDropdown.click();

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@role='listbox']//span[text()='" + nationality + "']"))).click();
            System.out.println(" Nationality set to: " + nationality);

            // ── 11. Select Gender ──────────────────────────────────────────────
            WebElement genderRadio = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//label[normalize-space()='" + gender + "']/preceding-sibling::input[@type='radio']")));
            if (!genderRadio.isSelected()) genderRadio.click();
            System.out.println(" Gender set to: " + gender);

            // ── 12. Select Marital Status ──────────────────────────────────────
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//label[text()='Marital Status']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text-input')]"))).click();
            Thread.sleep(500);
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@role='listbox']//span[text()='" + marital + "']"))).click();
            System.out.println(" Marital Status set to: " + marital);

            // ── 13. Save ───────────────────────────────────────────────────────
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//button[@type='submit' and normalize-space()='Save'])[1]"))).click();
            Thread.sleep(2000);
            System.out.println(" Personal details saved");

            // ── 14. Logout ────────────────────────────────────────────────────
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//li[@class='oxd-userdropdown']"))).click();
            Thread.sleep(500);
            click(By.xpath("//a[text()='Logout']"));
            waitForURL("login");
            System.out.println(" Logged out");

        } catch (NoSuchElementException e) {
            System.out.println(" Element not found: " + e.getMessage());
        } catch (TimeoutException e) {
            System.out.println(" Timeout: " + e.getMessage());
        } catch (WebDriverException e) {
            System.out.println(" WebDriver error: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println(" Browser closed. Test complete!");
        }
    }

    static void sendKeys(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(text);
    }

    static void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    static void waitForURL(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }
}