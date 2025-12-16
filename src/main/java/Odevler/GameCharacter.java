package Odevler;

//Builder Tasarım Deseni - GameCharacter
public class GameCharacter {
    public final String isim;
    public final String sinif;
    private final int guc;
    private final int dayaniklilik;
    private final int hiz;
    private final String silah;

    // Constructor private, sadece builder erişebilsin
    private GameCharacter(GameCharacterBuilder builder) {
        this.isim = builder.isim;
        this.sinif = builder.sinif;
        this.guc = builder.guc;
        this.dayaniklilik = builder.dayaniklilik;
        this.hiz = builder.hiz;
        this.silah = builder.silah;
    }

    @Override
    public String toString() {
        return "GameCharacter{" +
                "isim='" + isim + '\'' +
                ", sinif='" + sinif + '\'' +
                ", guc=" + guc +
                ", dayaniklilik=" + dayaniklilik +
                ", hiz=" + hiz +
                ", silah='" + silah + '\'' +
                '}';
    }

    //Builder sınıfı içerisinde new ifadesi (2 puan)
    public static class GameCharacterBuilder {
        private final String isim; // Zorunlu alan

        private String sinif = "Savaşçı"; // Varsayılan değer
        private int guc = 50;
        private int dayaniklilik = 50;
        private int hiz = 50;
        private String silah = "Kılıç";

        // Zorunlu alan için constructor
        public GameCharacterBuilder(String isim) {
            this.isim = isim;
        }

        public GameCharacterBuilder sinif(String sinif) {
            this.sinif = sinif;
            return this;
        }

        public GameCharacterBuilder guc(int guc) {
            this.guc = guc;
            return this;
        }

        public GameCharacterBuilder dayaniklilik(int dayaniklilik) {
            this.dayaniklilik = dayaniklilik;
            return this;
        }

        public GameCharacterBuilder hiz(int hiz) {
            this.hiz = hiz;
            return this;
        }

        public GameCharacterBuilder silah(String silah) {
            this.silah = silah;
            return this;
        }

        // En sonda karakter nesnesini oluşturuyor
        public GameCharacter build() {
            return new GameCharacter(this);
        }
    }
}