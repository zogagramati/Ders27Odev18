package Odevler;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.testng.Assert.*;

public class OdeV15_XpathTests {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) driver.quit();
    }

    private void clickByXpath(String xpath) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", el);
        try {
            el.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    private void typeByXpath(String xpath, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        el.clear();
        el.sendKeys(text);
    }

    @Test
    public void test_ClickButton_DynamicClickMessage() {
        driver.get("https://demoqa.com/elements");

        clickByXpath("//span[text()='Buttons']");
        clickByXpath("//button[text()='Click Me']");

        WebElement msgEl = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@id='dynamicClickMessage']"))
        );

        assertEquals(msgEl.getText(), "You have done a dynamic click",
                "Dynamic click mesajı beklenenle aynı olmalı!");
    }

    @Test
    public void test_WebTables_AddRecord_ThenEdit_AndVerify() {
        driver.get("https://demoqa.com/webtables");

        String firstName = "Deniz";
        String lastName = "Yazici";
        String email = "deniz.yazici15@test.com";
        String age = "30";
        String salary = "15000";
        String dept = "QA";

        String newLastName = "YaziciEdited";
        String newAge = "31";

        clickByXpath("//button[@id='addNewRecordButton']");

        typeByXpath("//input[@id='firstName']", firstName);
        typeByXpath("//input[@id='lastName']", lastName);
        typeByXpath("//input[@id='userEmail']", email);
        typeByXpath("//input[@id='age']", age);
        typeByXpath("//input[@id='salary']", salary);
        typeByXpath("//input[@id='department']", dept);

        clickByXpath("//button[@id='submit']");

        String rowByEmail = "//div[@class='rt-tr-group'][.//div[@class='rt-td' and text()='" + email + "']]";
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(rowByEmail)));
        assertTrue(driver.findElements(By.xpath(rowByEmail)).size() > 0, "Eklenen kayıt tabloda görünmeli!");

        clickByXpath(rowByEmail + "//span[@title='Edit']");

        typeByXpath("//input[@id='lastName']", newLastName);
        typeByXpath("//input[@id='age']", newAge);
        clickByXpath("//button[@id='submit']");

        String newLastNameCell = rowByEmail + "//div[@class='rt-td' and text()='" + newLastName + "']";
        String newAgeCell = rowByEmail + "//div[@class='rt-td' and text()='" + newAge + "']";

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(newLastNameCell)));

        assertTrue(driver.findElements(By.xpath(newLastNameCell)).size() > 0, "Last Name güncellenmeli!");
        assertTrue(driver.findElements(By.xpath(newAgeCell)).size() > 0, "Age güncellenmeli!");
    }
}
