package Odevler;

import java.util.List;
import java.util.function.Predicate;

public class AramaMetotlari {

    // Koşullu Arama Metodu
    public static <T> T ilkEsleseniBul(List<T> liste, Predicate<T> kosul) {
        for (T eleman : liste) {
            if (kosul.test(eleman)) {
                return eleman;
            }
        }
        return null;
    }

    // Stream API ile Arama
    public static Integer streamIleAra(List<Integer> liste, int arananDeger) {
        return liste.stream()
                .filter(sayi -> sayi.equals(arananDeger))
                .findFirst()
                .orElse(-1);
    }
}