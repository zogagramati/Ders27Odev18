package labaKurs;
import java.io.File;
import java.io.IOException;

public class DosyaIslemleri {
    public static void main(String[]args){
        //dosya oluşturma
        File dosya = new File( "test_dosyasi.txt");
        System.out.println("Dosya var mı?" + dosya.exists());

        //Fiziksel yaratma
        try{
            if(dosya.createNewFile()){
                System.out.println("Dosya başarıyla oluşturuldu. --> " + dosya.getName());
            }else{
                System.out.println("Dosya zaten var");
            }
        }catch(IOException e){
            System.out.println("Dosya oluşturma hatası");
            e.printStackTrace();
        }

        System.out.println("Dosya var mı? " + dosya.exists());
        System.out.println("Dosya tam yolu : " + dosya.getAbsolutePath());
        System.out.println("Dosya bir dizin mi? " + dosya.isDirectory());

        // dosya silme
        if(dosya.delete()){
            System.out.println("Dosya silindi " + dosya.getName());
        }else{
            System.out.println("Dosya silinemedi");
        }
        System.out.println("Dosya var mı? " + dosya.exists());
    }
}
