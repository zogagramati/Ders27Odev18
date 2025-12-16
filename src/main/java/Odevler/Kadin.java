package Odevler;

//  Kadın nesnesi oluşturma
public class Kadin extends Personel {

    public Kadin(String ad, String soyad, int dogumYili) {
        super(ad, soyad, dogumYili);
    }

    @Override
    public void emeklilikHesapla() {
        int suankiYil = 2025;
        int yas = suankiYil - this.getDogumYili();
        int emeklilikYasi = 60;
        int kalanYil = emeklilikYasi - yas;

        System.out.println(this.getAd() + " " + this.getSoyad() + " (Kadın)");
        System.out.println("Mevcut Yaş: " + yas);

        if (kalanYil > 0) {
            System.out.println("Emekliliğe kalan yıl: " + kalanYil);
        } else {
            System.out.println("Emekli olmuştur");
        }
    }
}