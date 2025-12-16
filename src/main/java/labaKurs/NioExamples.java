package labaKurs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class NioExamples {
    public static void main(String[] args){
        try{
            Path nioDosyaYolu = Paths.get("nio_log.txt");
            List<String> satirlar = new ArrayList<>();
            satirlar.add("------ NIO ile test başladı -------");
            satirlar.add("Adım 1 : Başarılı");
            satirlar.add("Adım 2 : Başarılı");
            satirlar.add("TEST BITTI");
            Files.write(nioDosyaYolu,satirlar);
            System.out.println("NIO ile dosya yazımı tamam");
        }catch (IOException e){
            e.printStackTrace();
        }
        try{
            Path nioDosyaYolu = Paths.get("nio_log.txt");
            System.out.println("Okunuyor...");
            List<String> okunanSatirlar = Files.readAllLines(nioDosyaYolu);
            for(String satir: okunanSatirlar){
                System.out.println(satir);
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
