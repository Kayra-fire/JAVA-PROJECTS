// HASAN KAYRA KARA
// Ogrenci No: 251202033
// Lab 11

public class TakimTuru implements YarismaTuru {
    private int dogruSayisi;
    private int yanlisSayisi;
    private int bonusSayisi;

    public TakimTuru(int dogruSayisi, int yanlisSayisi, int bonusSayisi) {
        this.dogruSayisi = dogruSayisi;
        this.yanlisSayisi = yanlisSayisi;
        this.bonusSayisi = bonusSayisi;
    }

    @Override
    public void turBilgisiYazdir() {
        System.out.println("Takim Turu");
        System.out.println("Dogru: " + dogruSayisi);
        System.out.println("Yanlis: " + yanlisSayisi);
        System.out.println("Bonus: " + bonusSayisi);
    }

    @Override
    public int puanHesapla() {
        return dogruSayisi * PuanKurallari.DOGRU_PUANI
                - yanlisSayisi * PuanKurallari.YANLIS_CEZASI
                + bonusSayisi * PuanKurallari.BONUS_PUANI;
    }
}
