public class KaraAraci extends Arac {
    private int tekerlekSayisi;
    private YakitTuru yakitTuru;

    public KaraAraci(String marka, String model, int yil, int tekerlekSayisi, YakitTuru yakitTuru) {
        super(marka, model, yil);
        this.tekerlekSayisi = tekerlekSayisi;
        this.yakitTuru = yakitTuru;
    }

    @Override
    public void bilgiYazdir() {
        super.bilgiYazdir();
        System.out.println("Tekerlek sayısı: " + tekerlekSayisi);
        System.out.println("Yakıt türü: " + yakitTuru);
    }
}
