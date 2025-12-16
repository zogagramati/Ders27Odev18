package Odevler;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class ClickButtonTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        // Elementlerin yüklenmesi için ufak bir implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterMethod
    public void teardown() {
        // Test bittikten sonra tarayıcıyı kapat
        bekle(2); // Ekranı son hâliyle 2 sn gör
        driver.quit();
    }

    @Test
    public void clickButtonTest() {
        // 1. Sayfaya git
        driver.get("https://demoqa.com/elements");
        bekle(1);

        // 2. Soldaki menüden "Buttons" seçeneğine tıkla (CSS selector ile)
        WebElement buttonsMenu = driver.findElement(By.cssSelector("li#item-4"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", buttonsMenu);
        bekle(1);
        buttonsMenu.click();
        bekle(1);

        // 3. Sayfadaki primary butonların sonuncusu "Click Me" butonu
        List<WebElement> primaryButtons =
                driver.findElements(By.cssSelector("div.mt-4 button.btn.btn-primary"));
        WebElement clickMeButton = primaryButtons.get(primaryButtons.size() - 1);

        // Reklam/overlay'e takılmamak için ekrana kaydır
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", clickMeButton);
        bekle(1);

        // 4. Click Me butonuna tıkla
        clickMeButton.click();
        bekle(1);

        // 5. Mesajı bul ve doğrula
        WebElement message = driver.findElement(By.cssSelector("#dynamicClickMessage"));
        String actualMessage = message.getText();

        Assert.assertEquals(
                actualMessage,
                "You have done a dynamic click",
                "Click Me mesajı beklenen gibi değil!"
        );
    }

    // Küçük beklemeler için yardımcı metod
    private void bekle(int saniye) {
        try {
            Thread.sleep(saniye * 1000L);
        } catch (InterruptedException e) {
            // görmezden gelebiliriz
        }
    }
}
