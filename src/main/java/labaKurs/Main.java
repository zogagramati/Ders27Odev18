package labaKurs;

public class Main {
    public static void main(String[] args){

       Bilgisayar ofisPC = new Bilgisayar.BilgisayarBuilder("HP")
               .islemci("i5")
               .ram(8)
               .depolama(256)
               .build();

       Bilgisayar oyuncuPC = new Bilgisayar.BilgisayarBuilder("IBM")
               .islemci("i9")
               .ram(16)
               .depolama(512)
               .build();


    System.out.println("Ofis PC:" + ofisPC);
    System.out.println("Oyun PC:" + oyuncuPC);




        /* ConfigurationManager config1 = ConfigurationManager.getInstance();
        ConfigurationManager config2 = ConfigurationManager.getInstance();

        System.out.println("Config1 dbURL =" + config1.getDatabaseUrl);
        System.out.println("Config2 dbURL =" + config2.getDatabaseUrl);

        if(config1 == config2){
            System.out.println("Bunlar Eşit!!");
             }
        */


    }
}
