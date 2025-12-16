package labaKurs;

public class HesapIslemleri {

    // Bölme işlemini yapan metod
    public static double bolmeIslemi(double sayi1, double sayi2) throws BolmeIslemiException {
        if (sayi2 == 0) {
            // Eğer ikinci sayı sıfırsa özel exception fırlat
            throw new BolmeIslemiException("Sıfıra bölme işlemi hatası!");
        }
        return sayi1 / sayi2;
    }
}
