package labaKurs;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class DosyaOkumaYazma {
    public static void main(String[] args){
        try(FileOutputStream fos = new FileOutputStream("yeni_dosya.txt")){
        String veri = "Merhaba dosya okuma yazma işlemleri";
        byte[] veriBytes = veri.getBytes(StandardCharsets.UTF_8);
        fos.write(veriBytes);
        System.out.println("Dosya başarı ile yazıldı");
    }catch (IOException e){
        System.out.println("Dosya yazma hatası");
        e.printStackTrace();
        }

        //Dosyaya okuma
        try(FileInputStream fis = new FileInputStream("yeni_dosya.txt")){
            System.out.println("Okunuyor...");
            int okunanByte;
            while((okunanByte = fis.read()) != -1){ //-1 dosyanın sonuna kadar gidecek
                System.out.print((char) okunanByte);
            }
            System.out.println("Okuma tamamlandı");
        }catch (IOException e){
            System.out.println("Dosya okuma hatası");
        }
    }

}
