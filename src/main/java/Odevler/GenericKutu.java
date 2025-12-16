package Odevler;

// Generic Sınıf Oluşturma
public class GenericKutu<T> {
    private T deger;

    public GenericKutu(T deger) {
        this.deger = deger;
    }

    public T getDeger() {
        return deger;
    }

    public void setDeger(T deger) {
        this.deger = deger;
    }

    // Tipine göre özel mesaj yazdıran metot
    public void degerYazdir() {
        if (deger instanceof String) {
            System.out.println("String değer: " + deger);
        } else if (deger instanceof Integer) {
            System.out.println("Integer değer: " + deger);
        } else {
            System.out.println("Genel değer: " + deger);
        }
    }
}