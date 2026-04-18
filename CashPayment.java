package CarMarketPlaceSystem;

public class CashPayment extends Payment {
    //Hierarchical Inheritance ( Cash Payment and Online Payment both extends Payment)

    private double cash;
    private double change;

    public CashPayment(int paymentId, Buyer buyer, Seller seller, Vehicle vehicle,
                       double amount, String paymentDate, double cash) {
        super(paymentId, buyer, seller, vehicle, amount, paymentDate);
        this.cash = cash;
    }

    @Override
    public void processPayment() {

    // Ensures transaction validity by checking if provided cash covers the amount
        if (cash >= amount) {
            paymentStatus = true;
            change = cash - amount;
            System.out.println("Cash payment successful");
            System.out.println("Change: " + change);
        } else {
            System.out.println("Insufficient cash");
        }
    }
}