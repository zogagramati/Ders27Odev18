package personel;

public class Departman {
    public static void main(String[] args) {
    // Personel nesneleri oluştur
    Personel person1 = new Personel();
    Personel person2 = new Personel();
    Personel person3 = new Personel();

    // Personel bilgilerini tanımla
    person1.id = 1;
    person1.name = "Deniz Yazıcı";
    person1.department = "Bilgi Teknolojileri";

    person2.id = 2;
    person2.name = "Mehmet Demir";
    person2.department = "Bilgi Teknolojileri";

    person3.id = 3;
    person3.name = "Necmi Kaya";
    person3.department = "Bilgi Teknolojileri";

    // Personelleri yazdır
    System.out.println("Departman Personelleri:");
    person1.yazdir();
    person2.yazdir();
    person3.yazdir();
}
}
