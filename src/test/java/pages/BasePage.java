package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public abstract class BasePage {


    protected void removeDemoQaAds() {

        executeJavaScript("var e=document.querySelector('#fixedban'); if(e) e.remove();");


        executeJavaScript("var e=document.querySelector('#adplus-anchor'); if(e) e.remove();");


        executeJavaScript(
                "document.querySelectorAll(\"iframe[id^='google_ads_iframe'], " +
                        "iframe[src*='googlesyndication'], " +
                        "iframe[src*='doubleclick'], " +
                        "iframe[id*='google_ads'], " +
                        "iframe[title*='Advertisement']\")" +
                        ".forEach(function(i){ i.remove(); });"
        );


        executeJavaScript(
                "document.querySelectorAll(\"div[id*='google_ads'], div[class*='ad'], div[id*='ad']\")" +
                        ".forEach(function(d){ if(d && d.style) { /* dokunma, sadece çok bariz olanları */ } });"
        );
    }


    protected void safeClick(SelenideElement el) {
        removeDemoQaAds();


        el.should(exist);
        el.scrollIntoView(true);
        el.shouldBe(visible);

        try {
            el.click();
        } catch (Exception e) {

            executeJavaScript("arguments[0].click();", el);
        }
    }


    protected void waitVisible(SelenideElement el) {
        el.should(exist).shouldBe(visible);
    }


    protected void waitText(SelenideElement el, String text) {
        el.should(exist).shouldBe(visible).shouldHave(text(text));
    }
}
