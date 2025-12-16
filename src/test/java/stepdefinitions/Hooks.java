package stepdefinitions;

import com.codeborne.selenide.Configuration;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class Hooks {

    @Before
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10000; // 10s
        Configuration.pageLoadTimeout = 60000;
        Configuration.browserSize = "1366x768";

    }

    @After
    public void tearDown() {
        closeWebDriver();
    }
}
