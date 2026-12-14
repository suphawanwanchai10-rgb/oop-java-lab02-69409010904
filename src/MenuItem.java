/**
 * Represents a menu item in a coffee shop with encapsulated fields and price validation.
 */
public class MenuItem {
    private static final double DEFAULT_PRICE = 10.0;

    private String itemId;
    private String itemName;
    private double price;
    private String category;

    /**
     * Default constructor initializing a placeholder menu item.
     */
    public MenuItem() {
        this.itemId = "M000";
        this.itemName = "Unknown Menu";
        this.price = DEFAULT_PRICE;
        this.category = "General";
    }

    /**
     * Parameterized constructor initializing all attributes with price validation.
     *
     * @param itemId   unique menu item code
     * @param itemName display name of the menu item
     * @param price    unit price in THB (must be greater than 0)
     * @param category menu category (e.g., Coffee, Tea, Bakery)
     */
    public MenuItem(String itemId, String itemName, double price, String category) {
        setItemId(itemId);
        setItemName(itemName);
        setCategory(category);
        setPrice(price);
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getPrice() {
        return price;
    }

    /**
     * Sets the item price. Rejects zero or negative values by warning and
     * falling back to the default price of 10.0 THB.
     *
     * @param price new price in THB
     */
    public void setPrice(double price) {
        if (price <= 0) {
            System.out.printf(
                "[Warning] ราคาของ \"%s\" ไม่ถูกต้อง (%.2f บาท) — ต้องมากกว่า 0 จึงตั้งค่าเริ่มต้นเป็น %.2f บาท%n",
                itemName, price, DEFAULT_PRICE
            );
            this.price = DEFAULT_PRICE;
            return;
        }
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Displays the menu item details.
     */
    public void displayInfo() {
        System.out.printf("[%s] %s (%s)%n%.2f บาท%n", itemId, itemName, category, price);
    }

    /**
     * Calculates the total price for the given quantity.
     *
     * @param quantity number of cups or pieces ordered
     * @return total price in THB
     */
    public double calculateTotal(int quantity) {
        if (quantity < 0) {
            return 0.0;
        }
        return this.price * quantity;
    }
}
