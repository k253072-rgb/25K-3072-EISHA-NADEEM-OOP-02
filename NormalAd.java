package CarMarketPlaceSystem;

public class NormalAd extends Advertisement{

    // Hierarchical Inheritance (Normal Ad and Featured Ad both extends Advertisement)

    private double basePrice;
    private int duration;

    public NormalAd(int adId, Vehicle vehicle, Seller seller, String postDate, double price, String expiryDate, double basePrice, int duration) {
        super(adId, vehicle, seller, postDate, price, expiryDate);
        this.basePrice = basePrice;
        this.duration = duration;
    }

    @Override
    public void calculateAdCharges(){
        double charges = basePrice * duration;
        System.out.println("Normal Ad charges: Rs. " + charges);
    }

    @Override
    public void displayAdType(){
        System.out.println("Normal Ad");
    }
}
