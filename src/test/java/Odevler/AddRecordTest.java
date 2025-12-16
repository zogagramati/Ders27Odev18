package Odevler;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class AddRecordTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterMethod
    public void teardown() {
        bekle(2); // Son hâlini 2 sn gör
        driver.quit();
    }

    @Test
    public void addAndEditRecordTest() {
        driver.get("https://demoqa.com/webtables");
        bekle(1);

        // 1. "ADD" butonuna tıkla
        WebElement addButton = driver.findElement(By.cssSelector("button#addNewRecordButton"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addButton);
        bekle(1);
        addButton.click();
        bekle(1);

        // 2. Form alanlarını doldur
        String email = "deniz@test.com";

        driver.findElement(By.cssSelector("input#firstName")).sendKeys("Deniz");
        driver.findElement(By.cssSelector("input#lastName")).sendKeys("Yazici");
        driver.findElement(By.cssSelector("input#userEmail")).sendKeys(email);
        driver.findElement(By.cssSelector("input#age")).sendKeys("35");
        driver.findElement(By.cssSelector("input#salary")).sendKeys("50000");
        driver.findElement(By.cssSelector("input#department")).sendKeys("QA");

        bekle(1);

        // 3. Kaydet
        driver.findElement(By.cssSelector("button#submit")).click();
        bekle(1);

        // 4. Tablodaki satırlar arasında bizim kaydı bul (email üzerinden)
        List<WebElement> rows = driver.findElements(By.cssSelector(".rt-tbody .rt-tr-group"));

        WebElement targetRow = null;

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.cssSelector(".rt-td"));
            if (cells.size() > 3) {
                String rowEmail = cells.get(3).getText(); // 4. sütun email
                if (email.equals(rowEmail)) {
                    targetRow = row;
                    break;
                }
            }
        }

        // Kayıt bulundu mu?
        Assert.assertNotNull(targetRow, "Eklenen kayıt tabloda bulunamadı!");

        // 5. Bu satırın içindeki Edit butonuna tıkla
        WebElement editButtonInRow = targetRow.findElement(By.cssSelector("span[title='Edit']"));

        // Reklam iframeleri altta olduğu için, edit ikonunu ekrana yukarıya kaydıralım
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", editButtonInRow);
        bekle(1);

        editButtonInRow.click();
        bekle(1);

        // 6. Yaş alanını 35'ten 36'ya güncelle
        WebElement ageInput = driver.findElement(By.cssSelector("input#age"));
        ageInput.clear();
        ageInput.sendKeys("36");
        bekle(1);

        driver.findElement(By.cssSelector("button#submit")).click();
        bekle(1);

        // 7. Tekrar tabloda email ile satırı bul ve yaş hücresini oku
        rows = driver.findElements(By.cssSelector(".rt-tbody .rt-tr-group"));
        String updatedAge = null;

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.cssSelector(".rt-td"));
            if (cells.size() > 3) {
                String rowEmail = cells.get(3).getText();
                if (email.equals(rowEmail)) {
                    updatedAge = cells.get(2).getText(); // 3. sütun: Age
                    break;
                }
            }
        }

        // 8. Doğru güncellenmiş mi kontrol et
        Assert.assertEquals(
                updatedAge,
                "36",
                "Kaydın yaşı düzenlendikten sonra beklenen değere güncellenmemiş!"
        );
    }

    private void bekle(int saniye) {
        try {
            Thread.sleep(saniye * 1000L);
        } catch (InterruptedException e) {
            // boş bırakabiliriz
        }
    }
}
