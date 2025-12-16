package labaKurs;

public class Muhasebe {
    // Sabit değerler
    static int gunlukUcret = 2000;

    public static void main(String[] args) {

        int calismaGun1 = 18;
        int calismaGun2 = 22;
        int calismaGun3 = 27;

        System.out.println("18 gün çalışan maaşı: " + maasHesapla(calismaGun1) + " TL");
        System.out.println("22 gün çalışan maaşı: " + maasHesapla(calismaGun2) + " TL");
        System.out.println("27 gün çalışan maaşı: " + maasHesapla(calismaGun3) + " TL");
    }

    public static int maasHesapla(int calismaGunu) {

        //3'lü operatör kullanımı
        boolean gecerliMi = (calismaGunu > 0) ? true : false;

        if (!gecerliMi) {
            System.out.println("Geçersiz gün sayısı!");
            return 0;
        }

        int maas = calismaGunu * gunlukUcret;

        // Prim hesaplaması
        if (calismaGunu > 25) {
            int ekstraGun = calismaGunu - 25;
            maas += 5 * 1000;        // 20–25 arası toplam prim
            maas += ekstraGun * 3000; // 25 üstü prim
        }
        else if (calismaGunu > 20) {
            int ekstraGun = calismaGunu - 20;
            maas += ekstraGun * 1000;
        }

        return maas;
    }
}
