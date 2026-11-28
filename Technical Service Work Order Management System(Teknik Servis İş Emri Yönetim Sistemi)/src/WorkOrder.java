/**
 * Lab 5 - Teknik Servis İş Emri Yönetim Sistemi
 * Öğrenci: Hasan Kayra Kara
 * Öğrenci No: 251202033
 */
public class WorkOrder {
    private String customerName;
    private String deviceType;
    private int orderId;

    private static int totalOrders = 0;

    public WorkOrder(String customerName, String deviceType) {
        this.customerName = customerName;
        this.deviceType = deviceType;
        totalOrders++;
        this.orderId = totalOrders;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public int getOrderId() {
        return orderId;
    }

    public static int getTotalOrders() {
        return totalOrders;
    }

    public void displayInfo() {
        System.out.println("İş emri numarası: " + orderId);
        System.out.println("Müşteri adı: " + customerName);
        System.out.println("Cihaz türü: " + deviceType);
        System.out.println("----------------------------");
    }

    // finalize() Java 21'de deprecated durumundadır. Ödev gereği gösterilmiştir.
    // GC'nin bu metodu çalıştıracağı garanti değildir.
    @Override
    @SuppressWarnings("removal")
    protected void finalize() throws Throwable {
        try {
            System.out.println("İş emri " + orderId + " finalize edildi.");
        } finally {
            super.finalize();
        }
    }
}
