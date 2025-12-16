package labaKurs;

public class Hatalar {
    public static void main(String args[]){
        //Null pointer exception
      //  String text = null;
      //  System.out.println(text.length());

        //ArrayIndexOutOfBounds
       // int[] sayilar = {1,2,3};
        //System.out.println(sayilar[3]);

        //Arithmetic
        //int sonuc = 10/0;

        int[] numbers = {1,2,3,4,5};
        int sum = 0;

        //Dizideki elemanların toplamını hesaplama

        for (int i = 0; i < numbers.length; i++){
            sum += numbers[i];
        }

        System.out.println("Toplam : " + sum);

    }
}
