package labaKurs;

public class ArabaTest {
    public static void main(String[] args){
        //Araba sınıfından iki tane nesne oluştur
        Araba araba1 = new Araba();
        Araba araba2 = new Araba();

        // Arabaların özelliklerini tanımla
        araba1.marka = "Toyota";
        araba1.model = "Corolla";
        araba1.renk = "Beyaz";

        araba2.marka = "Honda";
        araba2.model = "Civic";
        araba2.renk = "Mavi";

        //Araba işlemleri
        araba1.calistir();
        araba1.hizlan(50);
        araba1.durdur();

        araba2.calistir();
        araba2.hizlan(40);
        araba2.durdur();

    }
}
