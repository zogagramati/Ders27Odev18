package labaKurs;

public class Bilgisayar {
    public final String marka;
    public final String islemci;
    private final int ram;
    private final int depolama;

    // Constructor private, sadece builder erişebilsin diye
    private Bilgisayar(BilgisayarBuilder builder){
        this.marka = builder.marka;
        this.islemci = builder.islemci;
        this.ram = builder.ram;
        this.depolama = builder.depolama;

    }

    //getter methodlarını buraya ekleyebilirsiniz

    @Override
    public String toString(){
        return "Bilgisayar{" + "marka=" + marka + " - islemci=" + islemci + " - ram= " + ram + " - depolama " + depolama + " }";

    }
    public static class  BilgisayarBuilder{
        private final String marka; //final terimi ile markayı zorunlu alan yaptık

        private  String islemci = "Belirtilmedi"; //varsayılan değer ataması

        private int ram = 8;

        private int depolama = 512;

        //zorunlu alanları almak için constructor zorunlu
        public BilgisayarBuilder(String marka){
            this.marka = marka;
        }

        public BilgisayarBuilder islemci(String islemci){
            this.islemci = islemci;
            return this;
        }

        public BilgisayarBuilder ram(int ram){
            this.ram = ram;
            return this;
        }

        public BilgisayarBuilder depolama(int depolama){
            this.depolama = depolama;
            return this;
        }

        //En sonda bilgisayar nesnesini oluşturuyor
        public Bilgisayar build() {
            return new Bilgisayar(this);
        }



        
    }
}
