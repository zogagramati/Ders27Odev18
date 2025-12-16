package Odevler;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


import static com.codeborne.selenide.Selenide.open;

public class BaseSelenideTest {

    @BeforeMethod
    public void setUp() {
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.browser = "chrome";
        Configuration.timeout = 8000;

        // Ödevde istendiği gibi önce /elements sayfasına gidiyoruz
        open("/elements");
        WebDriverRunner.getWebDriver().manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriverRunner.closeWebDriver();
    }

    @BeforeClass
    public void setup() {
        Configuration.pageLoadTimeout = 120000;   // 120sn
        Configuration.timeout = 10000;           // element wait 10sn
        Configuration.browserSize = "1920x1080";
    }
}
