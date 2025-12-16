package labaKurs;

public enum Tarayici {
    CHROME("webdriver.chrome.driver", "120.0"),
    FIREFOX("webdriver.firefox.driver", "35.2"),
    SAFARI("webdriver.safari.driver", "76.3");

    private final String driverProperty;
    private final String driverVersion;

    private Tarayici(String driverProperty, String driverVersion){
        this.driverProperty = driverProperty;
        this.driverVersion = driverVersion;
    }
public String getDriverProperty(){
       return driverProperty;
}
public String getDriverVersion(){
        return driverVersion;
}
public void setupDriver(){
        System.out.println("Sistem ayağa kalkıyor");
        System.out.println("Ayarlanacak driver: " + this.driverProperty);
        System.out.println("Versiyon " + this.driverVersion);
        System.out.println(this.name() + " tarayıcı teste hazır");
}

}
