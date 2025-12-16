package labaKurs;

public class Kus extends Hayvan implements Ucabilir{

    public Kus(String isim, int yas) {
        super(isim, yas);
    }

    @Override
    public void sesCikar() {
        System.out.println("Cix");

    }

    @Override
    public void uc() {
        System.out.println(this.getIsim() + "uçuyooor...");

    }
}
