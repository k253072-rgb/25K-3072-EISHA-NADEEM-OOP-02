package CarMarketPlaceSystem;

public class Bike extends Vehicle implements Discountable, Taxable{

    //Hierarchical Inheritance ( Car and Bike both extends Vehicle)

    private static int totalBikes;
    private final double annualDepreciation = 0.2;
    // Depreciation rate is fixed to simulate real-world value decrease over time

    public Bike(int vehicleId, String brand, String model, int year, String color, double mileage, double price, double taxRate) {
        super(vehicleId, brand, model, year, color, mileage, price, taxRate);
        totalBikes++;
    }

    @Override
    public final void calculateResaleValue(){
        // Exponential decay formula used to simulate realistic depreciation over years

        int currentYear = java.time.Year.now().getValue();
        int age = currentYear - year;
        double resaleValue = price * Math.pow((1-annualDepreciation), age);
        System.out.printf("Resale Value: Rs. %.2f\n\n", resaleValue);
    }

    public void applyDiscount(double percentage) {
        if (percentage >= 0) {
            percentage = percentage / 100;
            price = price - (price * percentage);
            System.out.printf("Discounted Price: Rs. %.2f\n\n", price);
        }
        else {
            System.out.println("Incorrect discount percentage. Please try again");
        }
    }

    @Override
    public void applyTax() {
        price = price * (1 + (taxRate % 100));
        System.out.printf("Price after tax: Rs. %.2f\n\n", price);
    }

}
