
public class Pharmacy {

    private String medicineName;
    private int quantity;
    private double price;

    public Pharmacy(String medicineName,
                    int quantity, double price) {
        this.medicineName = medicineName;
        this.quantity = quantity;
        this.price = price;
    }

    public void displayMedicine() {
        System.out.println("Medicine: " + medicineName);
        System.out.println("Available Stock: " + quantity);
        System.out.println("Price: " + price);
    }

    public void sellMedicine(int amount) {
        if (amount > 0 && amount <= quantity) {
            quantity -= amount;
            System.out.println("Medicine sold successfully!");
        } else {
            System.out.println("Insufficient stock!");
        }
    }
}
