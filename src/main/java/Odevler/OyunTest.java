package Odevler;

//Her iki sınıfı kullanarak çalışan örnek
public class OyunTest {
    public static void main(String[] args) {

        System.out.println("--- OYUN SİMÜLASYONU ---");
        System.out.println();

        // Singleton - GameManager kullanımı
        System.out.println("--- Singleton Pattern: Game Manager ---");
        GameManager gameManager1 = GameManager.getInstance();
        GameManager gameManager2 = GameManager.getInstance();

        System.out.println("GameManager1 ve GameManager2 aynı mı?");
        if (gameManager1 == gameManager2) {
            System.out.println("Evet! Singleton çalışıyor - Aynı instance.");
        }

        System.out.println();

        // Oyun başlatma
        gameManager1.oyunuBaslat();
        gameManager1.oyuncuEkle();
        gameManager1.oyuncuEkle();

        System.out.println();

        // Builder - GameCharacter kullanımı
        System.out.println("--- Builder Pattern: Game Character ---");

        GameCharacter savasci = new GameCharacter.GameCharacterBuilder("Aragorn")
                .sinif("Savaşçı")
                .guc(80)
                .dayaniklilik(70)
                .hiz(60)
                .silah("Kılıç")
                .build();

        GameCharacter buyucu = new GameCharacter.GameCharacterBuilder("Gandalf")
                .sinif("Büyücü")
                .guc(90)
                .dayaniklilik(50)
                .hiz(40)
                .silah("Asa")
                .build();

        GameCharacter okcu = new GameCharacter.GameCharacterBuilder("Legolas")
                .sinif("Okçu")
                .guc(70)
                .dayaniklilik(60)
                .hiz(90)
                .silah("Yay")
                .build();

        System.out.println("Karakter 1: " + savasci);
        System.out.println("Karakter 2: " + buyucu);
        System.out.println("Karakter 3: " + okcu);

        System.out.println();

        // Her karakter için oyuncu ekle
        gameManager1.oyuncuEkle();

        System.out.println();

        // Seviye atla
        gameManager1.seviyeAtla();

        System.out.println();

        // Oyun durumu
        gameManager1.oyunBilgisiYazdir();

        System.out.println();
        System.out.println("--- OYUN SİMÜLASYONU TAMAMLANDI ---");
    }
}