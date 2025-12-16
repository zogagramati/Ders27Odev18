package labaKurs;

public class HelloWorld {

    public static void main(String[] args) {
        System.out.println("Hello World");
        String deneme = "Otomasyon";
        System.out.println("Uzunluk -->" + deneme.length());
        System.out.println("Hepsi Buyuk -->" + deneme.toUpperCase());
        System.out.println("Hepsi kucuk -->" + deneme.toLowerCase());
        System.out.println("Esit mi -->" + deneme.equals("Otomasyon"));
        System.out.println("Esit mi -->" + deneme.equals("otomasyon"));
        System.out.println("Baslangic -->" + deneme.startsWith("Oto"));
        System.out.println("Baslangic -->" + deneme.startsWith("yon"));
        System.out.println("Bitis -->" + deneme.endsWith("yon"));
        System.out.println("Bitis -->" + deneme.endsWith("Oto"));
        System.out.println("Substring -->" + deneme.substring(2,6));
        System.out.println("6. eleman -->" + deneme.charAt(6));

    }
}
