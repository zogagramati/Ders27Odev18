package Odevler;

// Singleton Tasarım Deseni - GameManager (
public class GameManager {

    //Kendi tipinde private static değişken
    private static GameManager instance;

    private int oyuncuSayisi;
    private String oyunDurumu;
    private int seviye;

    // Constructor'ı private yap
    private GameManager() {
        System.out.println("Game Manager başlatılıyor...");
        this.oyuncuSayisi = 0;
        this.oyunDurumu = "Beklemede";
        this.seviye = 1;
    }

    // getInstance public static olacak
    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    public void oyunuBaslat() {
        this.oyunDurumu = "Oyun Başladı";
        System.out.println("Oyun başlatıldı!");
    }

    public void oyuncuEkle() {
        this.oyuncuSayisi++;
        System.out.println("Yeni oyuncu eklendi. Toplam oyuncu: " + this.oyuncuSayisi);
    }

    public void seviyeAtla() {
        this.seviye++;
        System.out.println("Seviye atlandı! Yeni seviye: " + this.seviye);
    }

    public int getOyuncuSayisi() {
        return oyuncuSayisi;
    }

    public String getOyunDurumu() {
        return oyunDurumu;
    }

    public int getSeviye() {
        return seviye;
    }

    public void oyunBilgisiYazdir() {
        System.out.println("--- Oyun Bilgileri ---");
        System.out.println("Durum: " + this.oyunDurumu);
        System.out.println("Oyuncu Sayısı: " + this.oyuncuSayisi);
        System.out.println("Seviye: " + this.seviye);
    }
}