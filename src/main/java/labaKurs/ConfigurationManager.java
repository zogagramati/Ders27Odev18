package labaKurs;

public class ConfigurationManager {

    //2.Adım kendi tipinde private static değişken
    private static ConfigurationManager instance;
    public String getDatabaseUrl;

    private String databaseUrl;

  //1.adım Constructor ı private yap
    private ConfigurationManager(){
        System.out.println("Configuration Manager başlıyor...");
        this.databaseUrl = "jdbc:mysql://localhost:3306/mydb";

    }
    //3.adım getInstance public static olacak
    public static ConfigurationManager getInstance(){
        if(instance == null){
            instance = new ConfigurationManager();
        }
        return instance;
    }
}

