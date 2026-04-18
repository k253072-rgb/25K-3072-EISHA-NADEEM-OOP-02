package CarMarketPlaceSystem;

abstract public class Payment {

    // Hierarchical Inheritance: Payment is parent of CashPayment and OnlinePayment
    // This is used to avoid code duplication and promote reuse

    protected int paymentId;
    protected Buyer buyer;
    protected Seller seller;
    protected Vehicle vehicle;
    protected double amount;
    protected String paymentDate;
    protected boolean paymentStatus;

    public Payment(int paymentId, Buyer buyer, Seller seller, Vehicle vehicle, double amount, String paymentDate) {
        this.paymentId = paymentId;
        this.buyer = buyer;
        this.seller = seller;
        this.vehicle = vehicle;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentStatus = false;
    }

    public abstract void processPayment();

    public void verifyPayment() {
        if (paymentStatus)
            System.out.println("Payment verified");
        else
            System.out.println("Payment not completed");
    }

    public void generateReceipt() {
        if (paymentStatus) {
            System.out.println("----- RECEIPT -----");
            System.out.println("Payment ID: " + paymentId);
            System.out.println("Buyer: " + buyer.getName());
            System.out.println("Seller: " + seller.getName());
            System.out.println("Car: " + vehicle.getBrand());
            System.out.println("Amount: " + amount);
            System.out.println("Date: " + paymentDate);
        } else {
            System.out.println("Payment not completed");
        }
    }

    public void refundPayment() {
        if (paymentStatus) {
            paymentStatus = false;
            System.out.println("Refund successful");
        } else {
            System.out.println("No payment to refund");
        }
    }
}

