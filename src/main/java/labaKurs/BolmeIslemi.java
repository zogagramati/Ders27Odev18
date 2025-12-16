package labaKurs;

public class BolmeIslemi {
    public static void main(String[] args) {
        System.out.println("Bölme işlemi testi başlatılıyor...");

        try {
            // Normal durumda çalışır
            double sonuc1 = HesapIslemleri.bolmeIslemi(10, 2);
            System.out.println("10 / 2 = " + sonuc1);

            // Hatalı durumda özel exception fırlatılır
            double sonuc2 = HesapIslemleri.bolmeIslemi(10, 0);
            System.out.println("10 / 0 = " + sonuc2);

        } catch (BolmeIslemiException ex) {
            System.out.println("Hata yakalandı: " + ex.getMessage());
        } finally {
            System.out.println("Test tamamlandı.");
        }
    }
}
