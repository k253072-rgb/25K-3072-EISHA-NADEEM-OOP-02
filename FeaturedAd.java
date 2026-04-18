package CarMarketPlaceSystem;

public class FeaturedAd extends Advertisement{

    //Hierarchical Inheritance ( FeaturedAd and NormalAd both extends Advertisement)

    private double basePrice;
    private String featureLevel; // (Gold, Silver, Bronze)
    private int priorityRank;    // (1, 2, 3)
    private String highlightColor;
    private double extraCharges;
    private static final int FACTOR = 500;

    public FeaturedAd(int adId, Vehicle vehicle, Seller seller, String postDate, double price, String expiryDate, double basePrice, String featureLevel, int priorityRank, String highlightColor, double extraCharges) {
        super(adId, vehicle, seller, postDate, price, expiryDate);
        this.basePrice = basePrice;
        this.featureLevel = featureLevel;
        this.priorityRank = priorityRank;
        this.highlightColor = highlightColor;
        this.extraCharges = extraCharges;
    }

    @Override
    public void calculateAdCharges(){
        double charges = basePrice * extraCharges + (priorityRank * FACTOR);
        System.out.println("Featured Ad charges: Rs. " + charges);
    }

    public void highlightAd() {
        System.out.println("This ad is highlighted in " + highlightColor + " color!");
    }

    public void showOnTop() {
        System.out.println("Showing on top with priority rank: " + priorityRank);
    }

    @Override
    public void displayAdType() {
        System.out.println("Featured Ad");
    }
}
