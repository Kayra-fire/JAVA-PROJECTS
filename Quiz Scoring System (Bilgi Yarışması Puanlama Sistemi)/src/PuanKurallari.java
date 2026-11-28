// HASAN KAYRA KARA
// Ogrenci No: 251202033
// Lab 11

public final class PuanKurallari {
    public static final int DOGRU_PUANI = 10;
    public static final int YANLIS_CEZASI = 3;
    public static final int BONUS_PUANI = 5;

    public static void puanKurallariniYazdir() {
        System.out.println("Puanlama Kurallari:");
        System.out.println("Dogru cevap: +" + DOGRU_PUANI);
        System.out.println("Yanlis cevap: -" + YANLIS_CEZASI);
        System.out.println("Bonus soru: +" + BONUS_PUANI);
    }
}
