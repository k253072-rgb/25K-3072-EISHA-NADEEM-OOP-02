package CarMarketPlaceSystem;

public abstract class Advertisement implements Discountable {

    //Advertisement implements Discountable to apply discount based on different logics or situations
    // Hierarchical Inheritance: Advertisement is parent of FeaturedAD and NormalAd
    // This is used to avoid code duplication and promote reuse

    protected int adId;
    protected Vehicle vehicle;
    protected Seller seller;
    protected String postDate;
    protected double price;
    protected String expiryDate;
    protected String status;
    protected final int maxAdDuration = 30;
    // Maximum allowed duration is fixed to prevent excessively long listings
    // This acts as a business rule constraint

    public Advertisement(int adId, Vehicle vehicle, Seller seller, String postDate, double price, String expiryDate) {
        this.adId = adId;
        this.vehicle = vehicle;
        this.seller = seller;
        this.postDate = postDate;
        this.price = price;
        this.expiryDate = expiryDate;
        this.status = "Unsold";
    }

    public int getAdId() {
        return adId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Seller getSeller() {
        return seller;
    }

    public String getPostDate() {
        return postDate;
    }

    public double getPrice() {
        return price;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void displayDetails() {
        vehicle.displayInfo();
    }

    public void displaySellerDetails() {
        seller.displayInfo();
    }

    public void extendExpiry(String newDate) {
        this.expiryDate = newDate;
    }

    public void markAsSold() {
        this.status = "Sold";
    }

    abstract void calculateAdCharges();

    abstract void displayAdType();

    @Override
    public void applyDiscount(double percentage) {
        if (percentage >= 0) {
            // Percentage is converted to decimal to simplify calculation logic
            percentage = percentage / 100;
            price = price - (price * percentage);
            System.out.printf("Discounted Price: Rs. %.2f\n\n", price);
        } else {
            System.out.println("Incorrect discount percentage. Please try again");
        }
    }
}
