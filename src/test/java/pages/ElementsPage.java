package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class ElementsPage extends BasePage {


    private final SelenideElement buttonsMenuItem =
            $x("//span[normalize-space()='Buttons']");

    public void openElements() {
        open("https://demoqa.com/elements");
        removeDemoQaAds();
    }

    public void clickButtonsFromLeftMenu() {
        removeDemoQaAds();


        buttonsMenuItem.should(exist).scrollIntoView(true).shouldBe(visible, enabled);


        safeClick(buttonsMenuItem);


        webdriver().shouldHave(urlContaining("/buttons"));
    }
}
