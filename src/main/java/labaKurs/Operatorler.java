package labaKurs;

public class Operatorler {
    // Sabit değerleri class seviyesine taşıdık
    static int gerekliMaas = 25000;
    static int gerekliKrediSkoru = 700;

    public static void main(String[] args) {
        // mevcut bilgiler
        int suandakiMaas = 30000;
        int suandakiSkor = 800;

        boolean krediSonuc = krediCekebilirMi(suandakiMaas, suandakiSkor);
        if(krediSonuc){
            System.out.println("Kredi çekebilirsiniz");
        }
        else{
            System.out.println("Krediniz onaylanmadı");
        }
    }

    // Metod main dışına taşındı
    public static boolean krediCekebilirMi(int maas, int skor){
        if (maas >= gerekliMaas && skor >= gerekliKrediSkoru) {
            return true;
        } else {
            return false;
        }
    }
}








         /*
    int gun = 3;
    String gunAdi;

    switch (gun){
        case 1:
            gunAdi = "Pazartesi";
        break;
        case 2:
            gunAdi= "Sali";
        break;
        case 3:
            gunAdi= "Çarşamba";
        break;

        default: gunAdi = "Geçersiz gun";
        break;

        }
        System.out.println("Gun ---> " + gunAdi);


         /*
       int a = 5;
       System.out.println(a < 10 && a++>5 );
       System.out.println(a);


        /*
        int yas = 18;
        boolean sinavGectiMi = false;
        // ehliyet alabilme senaryosu
        if (yas >= 18 && sinavGectiMi) {
            System.out.println("Ehliyet hayırlı olsun");
        }
            else if (yas < 18){
            System.out.println("Yaşınız tutmuyor");
            }
            else{
            System.out.println("Yaş tutuyor ama sınavı geçemediniz");
            }




        /*
        int x =10;
        int y = 3;

        System.out.println("Toplam " + (x+y));
        System.out.println("Fark " + (x-y));
        System.out.println("Çarpım " + (x*y));
        System.out.println("Bölme " + (x/y));
        System.out.println("Modülüs " + (x%y));

        System.out.println("Eşit mi " + (x == y));
        System.out.println("Eşit değil mi " + (x != y));
        System.out.println("Küçük mü " + (x < y));
        System.out.println("Büyük mü " + (x > y));

        boolean a = true;
        boolean b = false;
        boolean c = true;
        boolean d = false;
        System.out.println("a && b " + (a && b));
        System.out.println("a && c " + (a && c));
        System.out.println("a && d " + (b && d));
        System.out.println("a || b " + (a || b));
        System.out.println("a || c " + (a || c));
        System.out.println("a || d " + (b || d));
        System.out.println("!a " + (!a));
        System.out.println("!b " + (!b));

         */




