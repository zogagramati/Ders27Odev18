package labaKurs;

public class Dikdortgen extends Sekil{
    private int en;
    private int boy;

    public  Dikdortgen(int en, int boy){
        this.en = en;
        this.boy = boy;

    }
    @Override
    void cevreHesapla() {
        int cevre = 2 * (en + boy);
        System.out.println("Çevre = " + cevre);

    }

    @Override
    void alanHesapla() {
        int alan = en * boy;
        System.out.println("Alan = " + alan);


    }
}
