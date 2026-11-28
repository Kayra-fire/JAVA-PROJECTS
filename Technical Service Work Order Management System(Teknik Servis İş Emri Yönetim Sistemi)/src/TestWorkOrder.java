import java.util.Scanner;

/**
 * Lab 5 - Teknik Servis İş Emri Yönetim Sistemi
 * Öğrenci: Hasan Kayra Kara
 * Öğrenci No: 251202033
 */
public class TestWorkOrder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("1. müşterinin adı: ");
        String customerName1 = scanner.nextLine();
        System.out.print("1. cihazın türü: ");
        String deviceType1 = scanner.nextLine();
        WorkOrder order1 = new WorkOrder(customerName1, deviceType1);

        System.out.print("2. müşterinin adı: ");
        String customerName2 = scanner.nextLine();
        System.out.print("2. cihazın türü: ");
        String deviceType2 = scanner.nextLine();
        WorkOrder order2 = new WorkOrder(customerName2, deviceType2);

        System.out.println("\nOluşturulan iş emirleri:");
        order1.displayInfo();
        order2.displayInfo();
        System.out.println("Toplam iş emri: " + WorkOrder.getTotalOrders());

        WorkOrder temporaryOrder = order1;
        order1 = null;

        System.out.println("\norder1 = null olduktan sonra temporaryOrder ile erişim:");
        temporaryOrder.displayInfo();

        temporaryOrder = null;
        System.out.println("Garbage Collection talep ediliyor...");
        System.gc();

        // Toplam oluşturulan iş emri sayısı GC sonrasında değişmez.
        System.out.println("GC talebi sonrası toplam iş emri: " + WorkOrder.getTotalOrders());

        scanner.close();
    }
}
