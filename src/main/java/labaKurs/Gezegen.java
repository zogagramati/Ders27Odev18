package labaKurs;

public enum Gezegen {
    MERKÜR(1, 57.9, 2439, 58.6),
    VENÜS(2, 108.2, 6051, 243),
    DÜNYA(3, 149.6, 6371, 1),
    MARS(4, 227.9, 3389, 1.03),
    JÜPİTER(5, 778.5, 69911, 0.41),
    SATÜRN(6, 1434, 58232, 0.45),
    URANÜS(7, 2871, 25362, 0.72),
    NEPTÜN(8, 4495, 24622, 0.67);

    private final int siraNumarasi;
    private final double uzaklikMilyonKm;
    private final double yaricapKm;
    private final double donmeSuresiGun;

    // Constructor
    private Gezegen(int siraNumarasi, double uzaklikMilyonKm, double yaricapKm, double donmeSuresiGun) {
        this.siraNumarasi = siraNumarasi;
        this.uzaklikMilyonKm = uzaklikMilyonKm;
        this.yaricapKm = yaricapKm;
        this.donmeSuresiGun = donmeSuresiGun;
    }

    public int getSiraNumarasi() {
        return siraNumarasi;
    }

    public double getUzaklikMilyonKm() {
        return uzaklikMilyonKm;
    }

    public double getYaricapKm() {
        return yaricapKm;
    }

    public double getDonmeSuresiGun() {
        return donmeSuresiGun;
    }

    public void bilgileriYazdir() {
        System.out.println(this.name() + " gezegeni:");
        System.out.println("Sıra numarası: " + siraNumarasi);
        System.out.println("Uzaklık (Milyon km): " + uzaklikMilyonKm);
        System.out.println("Yarıçap (km): " + yaricapKm);
        System.out.println("Dönme süresi: " + donmeSuresiGun);
    }
}
