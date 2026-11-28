// HASAN KAYRA KARA
// Ogrenci No: 251202033
// Lab 11

public class BireyselTur implements YarismaTuru {
    private int dogruSayisi;
    private int yanlisSayisi;

    public BireyselTur(int dogruSayisi, int yanlisSayisi) {
        this.dogruSayisi = dogruSayisi;
        this.yanlisSayisi = yanlisSayisi;
    }

    @Override
    public void turBilgisiYazdir() {
        System.out.println("Bireysel Tur");
        System.out.println("Dogru: " + dogruSayisi);
        System.out.println("Yanlis: " + yanlisSayisi);
    }

    @Override
    public int puanHesapla() {
        return dogruSayisi * PuanKurallari.DOGRU_PUANI
                - yanlisSayisi * PuanKurallari.YANLIS_CEZASI;
    }
}
