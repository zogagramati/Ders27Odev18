package labaKurs;

import java.io.*;

public class TamponluDosyaOkumaYazma {
    public static void main(String[] args){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("test_log.txt"))){
            writer.write("---- Test Başladı ----");
            writer.newLine();
            writer.write("Adım 1: Ana Sayfa Açıldı");
            writer.newLine();
            writer.write("Adım 2: Login butonu tıklandı");
            writer.newLine();
            writer.write("Adım 3: Kullanıcı bilgileri girildi, giriş yapıldı, test başarılı");
            writer.newLine();
            writer.write("-------- TEST BITTI -------");

            System.out.println("Loglama tamamlandı");
        }catch (IOException e){
            System.out.println("Log dosyası yazım hatası " + e.getLocalizedMessage());
        }

        System.out.println("Log okunuyor...");
        try(BufferedReader reader = new BufferedReader(new FileReader("test_log.txt"))){
            String satir;
            while ((satir= reader.readLine()) != null){
                System.out.println(satir);
            }
        }catch (IOException e){
            System.out.println("Log okuma hatası " + e.getMessage());
        }
    }
}
