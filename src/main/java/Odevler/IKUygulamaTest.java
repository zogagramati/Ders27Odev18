package Odevler;

// OOP prensiplerine uygun çalıştırma
public class IKUygulamaTest {

    public static void main(String args[]) {

        System.out.println("--- İK UYGULAMASI TEST ---");


        // Personel nesneleri oluşturma
        Erkek lider1 = new Erkek("Zeki", "Yılmaz", 1980);
        Kadin personel1 = new Kadin("Alev", "Demir", 1990);
        Erkek personel2 = new Erkek("Kadir", "Kaya", 1985);
        Kadin personel3 = new Kadin("Leyla", "Şahin", 1975);
        Erkek yeniLider = new Erkek("Levent", "Çelik", 1978);



        // Departman oluşturma
        Departman yazilimDepartmani = new Departman("Yazılım Geliştirme", lider1);



        // Personel ekleme
        yazilimDepartmani.personelEkle(personel1);
        yazilimDepartmani.personelEkle(personel2);
        yazilimDepartmani.personelEkle(personel3);



        // Görev ekleme
        yazilimDepartmani.gorevEkle("Mobil uygulama geliştirme");
        yazilimDepartmani.gorevEkle("Web sitesi tasarımı");
        yazilimDepartmani.gorevEkle("Veritabanı optimizasyonu");



        // Departman bilgilerini yazdırma
        yazilimDepartmani.departmanBilgileriYazdir();



        // Görevi tamamlama
        yazilimDepartmani.gorevTamamla(0);



        // Takım lideri değiştirme
        yazilimDepartmani.takimLideriDegistir(yeniLider);



        // Personel çıkarma
        yazilimDepartmani.personelCikar(personel2);



        // Güncel departman bilgileri
        yazilimDepartmani.departmanBilgileriYazdir();


        System.out.println("--- EMEKLİLİK HESAPLAMALARI ---");


        // Emeklilik hesaplamaları
        lider1.emeklilikHesapla();

        personel1.emeklilikHesapla();


        personel3.emeklilikHesapla();


        yeniLider.emeklilikHesapla();


        System.out.println("--- TEST TAMAMLANDI ---");
    }
}