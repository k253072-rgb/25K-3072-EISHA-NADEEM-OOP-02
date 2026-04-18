package CarMarketPlaceSystem;

public class CreditCardPayment extends OnlinePayment {

    //Multi level Inheritance (Credit Card Payment -> Online Payment -> Payment)

    private String cardNumber;
    private String cardHolder;
    private String expiryDate;

    public CreditCardPayment(int paymentId, Buyer buyer, Seller seller, Vehicle vehicle,
                             double amount, String paymentDate,
                             String transactionId, String paymentMethod,
                             String cardNumber, String cardHolder,
                             String expiryDate) {

        super(paymentId, buyer, seller, vehicle, amount, paymentDate,
                transactionId, paymentMethod);

        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.expiryDate = expiryDate;
    }

    @Override
    public void processPayment() {
    // Basic validation using length check (simplified)

        if (cardNumber.length() == 16) {
            paymentStatus = true;
            System.out.println("Credit Card Payment Successful");
        } else {
            System.out.println("Invalid card details");
        }
    }
}