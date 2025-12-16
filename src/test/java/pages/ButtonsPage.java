package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class ButtonsPage extends BasePage {


    private final SelenideElement clickMeBtn =
            $x("//button[normalize-space()='Click Me']");

    private final SelenideElement dynamicClickMessage =
            $("#dynamicClickMessage");

    public void clickClickMe() {
        removeDemoQaAds();


        webdriver().shouldHave(urlContaining("/buttons"));

        clickMeBtn.should(exist).scrollIntoView(true).shouldBe(visible, enabled);
        safeClick(clickMeBtn);
    }

    public void verifyDynamicClickMessage(String expected) {
        dynamicClickMessage.should(exist).shouldBe(visible).shouldHave(text(expected));
    }
}
