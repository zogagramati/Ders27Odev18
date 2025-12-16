package Odevler;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;

import java.util.List;

public class MainJdbi {

    public static void main(String[] args) {


        String host = System.getenv("DB_HOST");
        String port = System.getenv("DB_PORT");
        String database = System.getenv("DB_NAME");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASS");


        if (host == null || port == null || database == null
                || username == null || password == null) {
            throw new RuntimeException(
                    "Database environment variables are not set!"
            );
        }

        String url = String.format(
                "jdbc:mysql://%s:%s/%s?sslMode=REQUIRED&trustServerCertificate=true",
                host, port, database
        );


        Jdbi jdbi = Jdbi.create(url, username, password);
        jdbi.installPlugin(new SqlObjectPlugin());


        jdbi.useExtension(PersonDao.class, dao -> {

            dao.createTable();
            System.out.println("Tablo oluşturuldu.");

            int id1 = dao.insert(new Person("Ahmet", "Yılmaz", "Yazılım Geliştirici", 15000));
            int id2 = dao.insert(new Person("Ayşe", "Kaya", "Test Uzmanı", 12000));
            int id3 = dao.insert(new Person("Mehmet", "Demir", "Proje Yöneticisi", 20000));

            System.out.println("Kayıtlar eklendi.");

            System.out.println("\n--- TÜM KAYITLAR ---");
            List<Person> list = dao.findAll();
            list.forEach(System.out::println);

            Person updated = new Person(
                    id2,
                    "Ayşe",
                    "Kaya",
                    "Kıdemli Test Uzmanı",
                    14000
            );
            dao.update(updated);
            System.out.println("\nAyşe güncellendi.");

            dao.delete(id3);
            System.out.println("Mehmet silindi.");

            System.out.println("\n--- SON DURUM ---");
            dao.findAll().forEach(System.out::println);
        });

        System.out.println("\nJDBI CRUD işlemleri tamamlandı.");
    }
}
