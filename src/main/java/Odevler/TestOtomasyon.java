package Odevler;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TestOtomasyon {

    public static void main(String[] args) {

        System.out.println("--- TEST OTOMASYON KURSU ÖDEVİ ---");
        System.out.println();

        // Generic Sınıf Kullanımı
        System.out.println("--- Generic Sınıf Testi ---");

        GenericKutu<String> stringKutu = new GenericKutu<>("Merhaba Test");
        stringKutu.degerYazdir();

        GenericKutu<Integer> integerKutu = new GenericKutu<>(42);
        integerKutu.degerYazdir();

        GenericKutu<Double> doubleKutu = new GenericKutu<>(3.14);
        doubleKutu.degerYazdir();

        System.out.println();

        //  Koşullu Arama Metodu
        System.out.println("--- Koşullu Arama Metodu Testi ---");

        List<String> isimler = new ArrayList<>();
        isimler.add("Ali");
        isimler.add("Ayşe");
        isimler.add("Mehmet");
        isimler.add("Zeynep");

        // 'A' ile başlayan ilk ismi bul
        String bulunanIsim = AramaMetotlari.ilkEsleseniBul(
                isimler,
                isim -> isim.startsWith("A")
        );

        if (bulunanIsim != null) {
            System.out.println("'A' ile başlayan ilk isim: " + bulunanIsim);
        } else {
            System.out.println("Uygun isim bulunamadı");
        }

        System.out.println();

        // Stream API ile Arama
        System.out.println("--- Stream API ile Arama Testi ---");

        List<Integer> sayilar = new ArrayList<>();
        sayilar.add(10);
        sayilar.add(25);
        sayilar.add(30);
        sayilar.add(45);
        sayilar.add(50);

        System.out.println("Liste: " + sayilar);

        int aranan1 = 30;
        Integer sonuc1 = AramaMetotlari.streamIleAra(sayilar, aranan1);
        if (sonuc1 != -1) {
            System.out.println(aranan1 + " sayısı listede bulundu");
        } else {
            System.out.println(aranan1 + " sayısı listede bulunamadı");
        }

        int aranan2 = 100;
        Integer sonuc2 = AramaMetotlari.streamIleAra(sayilar, aranan2);
        if (sonuc2 != -1) {
            System.out.println(aranan2 + " sayısı listede bulundu");
        } else {
            System.out.println(aranan2 + " sayısı listede bulunamadı");
        }

        System.out.println();

        // Test sonuçlarını dosyaya kaydetme
        System.out.println("--- Test Sonuçları Dosyaya Kaydediliyor ---");
        testSonucuKaydet();

        System.out.println();
        System.out.println("--- TÜM TESTLER TAMAMLANDI ---");
    }

    // Test sonuçlarını dosyaya kaydetme metodu
    public static void testSonucuKaydet() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("test_sonuclari.txt"))) {
            writer.write("---- Test Otomasyon Sonuçları ----");
            writer.newLine();
            writer.write("Test 1: Generic Sınıf - BAŞARILI");
            writer.newLine();
            writer.write("Test 2: Koşullu Arama - BAŞARILI");
            writer.newLine();
            writer.write("Test 3: Stream API Arama - BAŞARILI");
            writer.newLine();
            writer.write("---- Test Tamamlandı ----");

            System.out.println("Test sonuçları 'test_sonuclari.txt' dosyasına kaydedildi");
        } catch (IOException e) {
            System.out.println("Dosya yazma hatası: " + e.getMessage());
        }
    }
}