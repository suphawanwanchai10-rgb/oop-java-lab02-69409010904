/**
 * Simulates the coffee shop Order Cart workflow:
 * adding 4 items, removing 1 item, validating invalid prices, and printing a receipt.
 */
public class Main {
    public static void main(String[] args) {
        OrderCart cart = new OrderCart("ORD-2026-001");

        // 1. Create 4 menu items and add them to the cart
        System.out.println("=== 1. เพิ่มสินค้า 4 รายการลงตะกร้า ===");
        MenuItem espresso = new MenuItem("M001", "Espresso", 60.0, "Coffee");
        MenuItem greenTea = new MenuItem("M002", "Green Tea", 55.0, "Tea");
        MenuItem croissant = new MenuItem("M003", "Croissant", 75.0, "Bakery");
        MenuItem icedLatte = new MenuItem("M004", "Iced Latte", 65.0, "Coffee");

        cart.addItem(espresso);
        cart.addItem(greenTea);
        cart.addItem(croissant);
        cart.addItem(icedLatte);

        // 2. Remove 1 item from the cart by itemId
        System.out.println();
        System.out.println("=== 2. ลบสินค้าออก 1 รายการ (M002) ===");
        cart.removeItem("M002");

        // 3. Test price validation with negative and zero values
        System.out.println();
        System.out.println("=== 3. ทดสอบ Validation ราคาติดลบ / 0 ===");
        icedLatte.setPrice(-45.0);
        System.out.printf("ราคาปัจจุบันของ %s: %.2f บาท%n", icedLatte.getItemName(), icedLatte.getPrice());

        MenuItem zeroPriceTest = new MenuItem("M005", "Americano", 0.0, "Coffee");
        System.out.printf("ราคาปัจจุบันของ %s: %.2f บาท%n", zeroPriceTest.getItemName(), zeroPriceTest.getPrice());

        // 4. Print receipt showing remaining items in the cart and grand total
        System.out.println();
        System.out.println("=== 4. พิมพ์ใบเสร็จ ===");
        cart.printReceipt();
    }
}
