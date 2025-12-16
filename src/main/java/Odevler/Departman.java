package Odevler;

import java.util.ArrayList;

//Departman sınıfı tanımlama
public class Departman {
    private String departmanAdi;
    private Personel takimLideri;
    private ArrayList<Personel> personelListesi;
    private ArrayList<String> gorevListesi;

    public Departman(String departmanAdi, Personel takimLideri) {
        this.departmanAdi = departmanAdi;
        this.takimLideri = takimLideri;
        this.personelListesi = new ArrayList<>();
        this.gorevListesi = new ArrayList<>();
        System.out.println(departmanAdi + " departmanı oluşturuldu");
        System.out.println("Takım Lideri: " + takimLideri.getAd() + " " + takimLideri.getSoyad());
    }

    //Takım lideri değiştirme metodu
    public void takimLideriDegistir(Personel yeniLider) {
        System.out.println("Takım lideri değiştiriliyor...");
        System.out.println("Eski Lider: " + this.takimLideri.getAd() + " " + this.takimLideri.getSoyad());
        this.takimLideri = yeniLider;
        System.out.println("Yeni Lider: " + this.takimLideri.getAd() + " " + this.takimLideri.getSoyad());
    }

    // Personel ekleme metodu
    public void personelEkle(Personel personel) {
        personelListesi.add(personel);
        System.out.println(personel.getAd() + " " + personel.getSoyad() + " departmana eklendi");
    }

    // Personel çıkarma metodu
    public void personelCikar(Personel personel) {
        if (personelListesi.contains(personel)) {
            personelListesi.remove(personel);
            System.out.println(personel.getAd() + " " + personel.getSoyad() + " departmandan çıkarıldı");
        } else {
            System.out.println("Bu personel listede bulunamadı");
        }
    }

    //Personel değiştirme metodu
    public void personelDegistir(int index, Personel yeniPersonel) {
        if (index >= 0 && index < personelListesi.size()) {
            Personel eskiPersonel = personelListesi.get(index);
            personelListesi.set(index, yeniPersonel);
            System.out.println(eskiPersonel.getAd() + " yerine " + yeniPersonel.getAd() + " getirildi");
        } else {
            System.out.println("Geçersiz index");
        }
    }

    // Görev ekleme metodu
    public void gorevEkle(String gorev) {
        gorevListesi.add(gorev);
        System.out.println("Yeni görev eklendi: " + gorev);
    }

    // Görevi tamamlandı olarak işaretleme
    public void gorevTamamla(int index) {
        if (index >= 0 && index < gorevListesi.size()) {
            String gorev = gorevListesi.get(index);
            gorevListesi.set(index, gorev + " [TAMAMLANDI]");
            System.out.println("Görev tamamlandı: " + gorev);
        } else {
            System.out.println("Geçersiz görev index");
        }
    }

    // Departman bilgilerini yazdırma
    public void departmanBilgileriYazdir() {
        System.out.println("\n " + this.departmanAdi + " Departmanı");
        System.out.println("Takım Lideri: " + this.takimLideri.getAd() + " " + this.takimLideri.getSoyad());

        System.out.println("\nPersonel Listesi:");
        if (personelListesi.size() == 0) {
            System.out.println("Henüz personel eklenmemiş");
        } else {
            for (int i = 0; i < personelListesi.size(); i++) {
                Personel p = personelListesi.get(i);
                System.out.println((i + 1) + ". " + p.getAd() + " " + p.getSoyad());
            }
        }

        System.out.println("\nGörev Listesi:");
        if (gorevListesi.size() == 0) {
            System.out.println("Henüz görev eklenmemiş");
        } else {
            for (int i = 0; i < gorevListesi.size(); i++) {
                System.out.println((i + 1) + ". " + gorevListesi.get(i));
            }
        }
    }

    public Personel getTakimLideri() {
        return takimLideri;
    }

    public ArrayList<Personel> getPersonelListesi() {
        return personelListesi;
    }

    public ArrayList<String> getGorevListesi() {
        return gorevListesi;
    }
}