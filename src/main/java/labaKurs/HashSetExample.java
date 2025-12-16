package labaKurs;

import java.util.HashSet;

public class HashSetExample {
    public static void main(String args[]){
        HashSet<String> kayitliPostalar = new HashSet<>();
        kayitliPostalar.add("ali@gmail.com");
        kayitliPostalar.add("veli@gmail.com");
        kayitliPostalar.add("elif@gmail.com");

        String yeniPosta = "sinem@gmail.com";
        String yeniPosta2 = "ayse@gmail.com";
        if(kayitliPostalar.contains(yeniPosta)){
            System.out.println("HATA ---> bu mail zaten var." );
        }else{
            kayitliPostalar.add(yeniPosta);
            System.out.println("Kayıt başarıyla eklendi");
        }
        if(kayitliPostalar.contains(yeniPosta2)){
            System.out.println("HATA ---> bu mail zaten var." );
        }else{
            kayitliPostalar.add(yeniPosta2);
            System.out.println("Kayıt başarıyla eklendi");
        }
        System.out.println("Son set ----> " + kayitliPostalar);
    }

}
