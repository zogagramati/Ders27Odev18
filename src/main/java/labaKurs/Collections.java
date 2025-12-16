package labaKurs;

import java.util.ArrayList;
import java.util.LinkedList;

public class Collections {
    public static void main(String args[]){
       /* ArrayList<String> meyveler = new ArrayList<>();
        meyveler.add("Elma");
        meyveler.add("Armut");
        meyveler.add("Çilek");
        meyveler.remove( 2);
        System.out.println("Meyveler ----> " + meyveler); */
       /* ArrayList<String> sayfaLinkleri = new ArrayList<>();
        sayfaLinkleri.add("Ana Sayfa");
        sayfaLinkleri.add("Hakkımızda");
        sayfaLinkleri.add("Ürünler");
        sayfaLinkleri.add("İletişim");
        System.out.println("Toplam " + sayfaLinkleri.size() + " adet link var");
        System.out.println("İlk liste " + sayfaLinkleri);
        System.out.println("İkinci link : " + sayfaLinkleri.get(1));
        sayfaLinkleri.set(2, "Yeni ürünler");
        sayfaLinkleri.remove( "İletişim");
        System.out.println("Son liste " + sayfaLinkleri);
        if(sayfaLinkleri.contains("Ana Sayfa"));
            System.out.println("Ana Sayfa mevcut"); */


        LinkedList<String> geziRotasi = new LinkedList<>();
        geziRotasi.add("Paris");
        geziRotasi.add("Roma");
        //liste başına ekleme
        geziRotasi.addFirst("Tokyo");
        //liste sonuna ekleme
        geziRotasi.addLast("Londra");
        System.out.println("Gezi Rotası ---> " + geziRotasi);
        geziRotasi.removeFirst();
        System.out.println("Gezi Rotası ---> " + geziRotasi);


    }
}
