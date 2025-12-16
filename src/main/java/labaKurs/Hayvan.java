package labaKurs;

public abstract class Hayvan {
    private String isim;
    private int yas;

    public int getYas() {
        return yas;
    }

    public void setYas(int yas) {
        this.yas = yas;
    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }
    public Hayvan (String isim, int yas){
        this.isim = isim;
        this.yas = yas;
    }
    public void yemekYe(){
        System.out.println(this.isim + " yemek yiyor...");
    }
    public abstract void sesCikar();
}
