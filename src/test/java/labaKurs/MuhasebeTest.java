package labaKurs;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class MuhasebeTest {

    @Test
    public void maasHesaplamaBasitTest() {
        int calismaGun = 22;
        int hesaplananMaas = Muhasebe.maasHesapla(calismaGun);
        int beklenenMaas = 46000;
        Assert.assertEquals(hesaplananMaas, beklenenMaas,
                "22 gün çalışan için maaş yanlış hesaplandı!");
    }


    @DataProvider(name = "maasVerileri")
    public Object[][] maasVerileri() {
        return new Object[][]{
                // gun, beklenenMaaş
                {18, 36000},  // 18 * 2000
                {20, 40000},  // 20 * 2000
                {21, 43000},  // 21*2000 + 1*1000
                {22, 46000},  // 22*2000 + 2*1000
                {25, 55000},  // 25*2000 + 5*1000
                {27, 65000}   // 27*2000 + 5*1000 + 2*3000
        };
    }


    @Test(dataProvider = "maasVerileri")
    public void maasHesaplamaDataProviderTest(int calismaGun, int beklenenMaas) {

        int hesaplananMaas = Muhasebe.maasHesapla(calismaGun);

        Assert.assertEquals(
                hesaplananMaas,
                beklenenMaas,
                "Maaş hesaplaması hatalı! Gün sayısı: " + calismaGun
        );
    }
}
