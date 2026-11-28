public class Arac {
    private String marka;
    private String model;
    private int yil;

    public Arac(String marka, String model, int yil) {
        this.marka = marka;
        this.model = model;
        this.yil = yil;
    }

    public void calistir() {
        System.out.println(marka + " " + model + " çalıştırılıyor...");
    }

    public void durdur() {
        System.out.println(marka + " " + model + " durduruluyor...");
    }

    public void bilgiYazdir() {
        System.out.println("Marka: " + marka);
        System.out.println("Model: " + model);
        System.out.println("Yıl: " + yil);
    }
}
