// HASAN KAYRA KARA
// Ogrenci No: 251202033
// Lab 11

public class YarismaTest {
    public static void main(String[] args) {
        PuanKurallari.puanKurallariniYazdir();
        BireyselTur bireysel = new BireyselTur(8, 2);
        TakimTuru takim = new TakimTuru(10, 3, 2);

        System.out.println();
        bireysel.turBilgisiYazdir();
        System.out.println("Toplam puan: " + bireysel.puanHesapla());

        System.out.println();
        takim.turBilgisiYazdir();
        System.out.println("Toplam puan: " + takim.puanHesapla());
    }
}

//Hasan Kayra Kara