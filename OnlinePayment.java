package CarMarketPlaceSystem;

public class OnlinePayment extends Payment {

    //Hierarchical Inheritance ( Cash Payment and Online Payment both extends Payment)

    private String transactionId;
    private String paymentMethod; // JazzCash, EasyPaisa, Bank Transfer

    public OnlinePayment(int paymentId, Buyer buyer, Seller seller, Vehicle vehicle, double amount, String paymentDate,
                         String transactionId, String paymentMethod) {
        super(paymentId, buyer, seller, vehicle, amount, paymentDate);
        this.transactionId = transactionId;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public void processPayment() {
        // Transaction ID validation ensures payment was processed externally

        if (transactionId != null && !transactionId.isEmpty()) {
            paymentStatus = true;
            System.out.println("Online payment successful via " + paymentMethod);
        } else {
            System.out.println("Transaction failed");
        }
    }
}