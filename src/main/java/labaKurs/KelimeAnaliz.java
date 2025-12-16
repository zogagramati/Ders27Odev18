package labaKurs;

import java.util.HashSet;
import java.util.ArrayList;
import java.util.Random;

public class KelimeAnaliz {

    public static void main(String args[]) {

        // 1. ADIM: Kelime dizisi oluşturma
        String[] kelimeDizisi = {"kalem", "elalem", "kelam", "kelime", "kitap", "defter"};

        System.out.println("=== TEKRARLI HARF BULUCU ===");
        System.out.println("Kelime Dizisi: ");
        for(int i = 0; i < kelimeDizisi.length; i++) {
            System.out.print(kelimeDizisi[i]);
            if(i < kelimeDizisi.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("\n");

        // Tekrarlı harf içeren kelimeleri tutacak liste
        ArrayList<String> tekrarliKelimeler = new ArrayList<>();

        // 2. ADIM: Her kelimeyi kontrol et
        for(int i = 0; i < kelimeDizisi.length; i++) {
            String kelime = kelimeDizisi[i];

            System.out.println("Kontrol ediliyor: " + kelime);

            // Kelimedeki harfleri kontrol etmek için HashSet kullanıyoruz
            boolean tekrarVarMi = tekrarKontrol(kelime);

            if(tekrarVarMi) {
                System.out.println("---> '" + kelime + "' kelimesinde tekrar eden harf VAR!");
                tekrarliKelimeler.add(kelime);
            } else {
                System.out.println("---> '" + kelime + "' kelimesinde tekrar eden harf YOK");
            }

            // 3. ADIM: İki kelime bulunca aramayı durdur
            if(tekrarliKelimeler.size() == 2) {
                System.out.println("\n*** 2 adet tekrarlı kelime bulundu, arama sonlandırılıyor ***\n");
                break;
            }
        }

        // Sonuçları yazdır
        if(tekrarliKelimeler.size() >= 2) {
            System.out.println("Tekrar eden harf içeren 2 kelime: " +
                    tekrarliKelimeler.get(0) + ", " + tekrarliKelimeler.get(1));

            // 4. ADIM: Harf listesi oluştur ve rastgele metin oluştur
            HashSet<Character> harfListesi = harfListesiOlustur(
                    tekrarliKelimeler.get(0),
                    tekrarliKelimeler.get(1)
            );

            System.out.println("Toplanan benzersiz harfler: " + harfListesi);

            String yeniMetin = rastgeleMetinOlustur(harfListesi);
            System.out.println("\nOluşturulan metin: " + yeniMetin);

        } else {
            System.out.println("UYARI: Yeterli sayıda tekrarlı kelime bulunamadı!");
        }
    }

    // Kelimedeki tekrar eden harf olup olmadığını kontrol eden metod
    public static boolean tekrarKontrol(String kelime) {
        HashSet<Character> gorulenHarfler = new HashSet<>();

        // Her harfi kontrol et
        for(int i = 0; i < kelime.length(); i++) {
            char harf = kelime.charAt(i);

            // Eğer bu harf daha önce görülmüşse, tekrar var demektir
            if(gorulenHarfler.contains(harf)) {
                return true;
            }

            // Harfi kaydet
            gorulenHarfler.add(harf);
        }

        return false;
    }

    // İki kelimeden benzersiz harf listesi oluştur
    public static HashSet<Character> harfListesiOlustur(String kelime1, String kelime2) {
        HashSet<Character> harfler = new HashSet<>();

        System.out.println("\nHarf listesi oluşturuluyor...");

        // İlk kelimenin harflerini ekle
        for(int i = 0; i < kelime1.length(); i++) {
            harfler.add(kelime1.charAt(i));
        }

        // İkinci kelimenin harflerini ekle
        for(int i = 0; i < kelime2.length(); i++) {
            harfler.add(kelime2.charAt(i));
        }

        return harfler;
    }

    // Harf listesinden rastgele metin oluştur
    public static String rastgeleMetinOlustur(HashSet<Character> harfListesi) {
        ArrayList<Character> harflerArrayList = new ArrayList<>(harfListesi);
        Random random = new Random();
        String yeniMetin = "";

        // Harf listesi kadar rastgele harf seç
        int metinUzunlugu = harflerArrayList.size();

        for(int i = 0; i < metinUzunlugu; i++) {
            int rastgeleIndex = random.nextInt(harflerArrayList.size());
            yeniMetin += harflerArrayList.get(rastgeleIndex);
        }

        return yeniMetin;
    }
}