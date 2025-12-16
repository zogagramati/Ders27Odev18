package labaKurs;

public class Kedi extends Hayvan{
    public Kedi(String isim, int yas) {
        super(isim, yas);
    }

    @Override
    public void sesCikar() {
        System.out.println("Miyav");
    }

    //public void suIc(){
        //System.out.println("Kedi su içiyor");
    //}
}
