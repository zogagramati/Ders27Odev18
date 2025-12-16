package labaKurs;

public class EnumDersi {
    public static void main(String args[]){
       Tarayici kullanilacakTarayici = Tarayici.CHROME;
       System.out.println("Seçili tarayici = " + kullanilacakTarayici);
       System.out.println("Property = " + kullanilacakTarayici.getDriverProperty());
       kullanilacakTarayici.setupDriver();

       //Enum'dan Stringe
        String tarayiciAdi = Tarayici.CHROME.name();
        System.out.println("Tarayici adı: " + tarayiciAdi);

        //String den Enum a
        String secilecekTarayici = "FIREFOX";
        Tarayici secilecekYeniTarayici = Tarayici.valueOf(secilecekTarayici);
        System.out.println("Seçilecek Tarayıcı: " + secilecekYeniTarayici);

        /*
        KullaniciRol gecerliKullaniciRolu = KullaniciRol.ADMIN;
        System.out.println("Geçerli kullanici rolu: " + gecerliKullaniciRolu);

        System.out.println("Sistemde ki tum roler :");
        for(KullaniciRol rol : KullaniciRol.values()){
            System.out.println(rol + " (Sira no: " + rol.ordinal() +")");
        }

        String rolText = "EDITOR";
        KullaniciRol secilenRol = KullaniciRol.valueOf(rolText);
        System.out.println("Secilen rol: " + secilenRol);

        KullaniciRol mevcutRol = KullaniciRol.EDITOR;
        switch (mevcutRol){
            case ADMIN:
                System.out.println("Hoşgeldiniz, yetkileriniz sınırsız");
                break;
            case EDITOR:
                System.out.println("Holgediniz, içerik oluşturabilir, editleyebilrisiniz");
                break;
            case VIEWER:
                System.out.println("Hoşgeldiniz, sadece görüntülemeye yetkiniz var");
                break;
            default:
                System.out.println("Geçersiz kullanıcı rolü");
        }

         */
    }
}
