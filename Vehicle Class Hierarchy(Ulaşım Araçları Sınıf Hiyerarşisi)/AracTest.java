public class AracTest {
    public static void main(String[] args) {
        Arac arac = new Arac("Toyota", "Corolla", 2020);
        KaraAraci karaAraci = new KaraAraci("Mercedes", "Actros", 2022, 6, YakitTuru.DIZEL);
        Otomobil otomobil = new Otomobil("Tesla", "Model 3", 2024, 4, YakitTuru.ELEKTRIK, 4);

        System.out.println("--- ARAC ---");
        arac.calistir();
        arac.bilgiYazdir();
        arac.durdur();

        System.out.println("\n--- KARA ARACI ---");
        karaAraci.calistir();
        karaAraci.bilgiYazdir();
        karaAraci.durdur();

        System.out.println("\n--- OTOMOBIL ---");
        otomobil.calistir();
        otomobil.bilgiYazdir();
        otomobil.klimaAc();
        otomobil.durdur();
    }
}
