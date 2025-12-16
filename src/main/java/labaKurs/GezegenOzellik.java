package labaKurs;

public class GezegenOzellik {
    public static void main(String[] args) {
        System.out.println("Güneş Sistemindeki Gezegenler:");

        // Tüm gezegenleri yazdır
        for (Gezegen gezegen : Gezegen.values()) {
            gezegen.bilgileriYazdir();
        }

    }
}
