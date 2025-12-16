package labaKurs;

import java.util.HashMap;

public class HashMapExample {
    public static void main(String args[]){
        HashMap<String, String> testOrtamBilgileri = new HashMap<>();
        testOrtamBilgileri.put("url", "https://www.test.com");
        testOrtamBilgileri.put("kullaniciAdi", "test_user");
        testOrtamBilgileri.put("sifre", "12345");
        testOrtamBilgileri.put("tarayici", "Chrome");

        System.out.println("Testin URL'i ----> " + testOrtamBilgileri.get("url"));
        System.out.println("Tarayici ----> " + testOrtamBilgileri.get("tarayici"));

        testOrtamBilgileri.put("tarayici", "Firefox");
        System.out.println("Tarayici ----> " + testOrtamBilgileri.get("tarayici"));
    }
}
