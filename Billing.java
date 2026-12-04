
public class Billing {

    private double consultationFee;
    private double medicineFee;
    private double roomFee;

    public Billing(double consultationFee,
                   double medicineFee,
                   double roomFee) {
        this.consultationFee = consultationFee;
        this.medicineFee = medicineFee;
        this.roomFee = roomFee;
    }

    public double calculateTotal() {
        return consultationFee + medicineFee + roomFee;
    }

    public void displayBill() {
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("Medicine Fee: " + medicineFee);
        System.out.println("Room Fee: " + roomFee);
        System.out.println("Total Bill: " + calculateTotal());
    }
}
