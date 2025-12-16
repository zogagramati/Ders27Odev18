package labaKurs;

public class Kopek extends Hayvan{
    public Kopek(String isim, int yas) {
        super(isim, yas);
    }

    @Override
    public void sesCikar() {
        System.out.println("Hav hav hav");
    }

    @Override
    public void yemekYe() {
        System.out.println(this.getIsim() + "yemek yiyor rahatsız etme");
    }

}
