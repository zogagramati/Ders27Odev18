package labaKurs;

public class Araba {
    String marka;
    String model;
    String renk;
    int hiz;

    void calistir() {
        System.out.println(marka + " arabası çalıştırıldı");

    }
    void durdur() {
        System.out.println(marka + " arabası durduruldu");
    }
    void hizlan(int artis) {
        hiz += artis;
        System.out.println(marka + " arabası " + artis + " km/s hızlandı" );
    }
}
