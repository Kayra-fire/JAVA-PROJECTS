public class Otomobil extends KaraAraci {
    private int kapiSayisi;

    public Otomobil(String marka, String model, int yil, int tekerlekSayisi, YakitTuru yakitTuru, int kapiSayisi) {
        super(marka, model, yil, tekerlekSayisi, yakitTuru);
        this.kapiSayisi = kapiSayisi;
    }

    public void klimaAc() {
        System.out.println("Otomobilin kliması açıldı.");
    }

    @Override
    public void bilgiYazdir() {
        super.bilgiYazdir();
        System.out.println("Kapı sayısı: " + kapiSayisi);
    }
}
