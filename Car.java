package CarMarketPlaceSystem;

public class Car extends Vehicle implements Discountable, Taxable{

    //Hierarchical Inheritance ( Car and Bike both extends Vehicle)
    // Car is parent of ElectricCar

    private String type;   //auto / manual
    private static int totalCars;
    private final double annualDepreciation = 0.1;
    // Depreciation rate is fixed to simulate real-world value decrease over time

    public Car(int vehicleId, String brand, String model, int year, String color, double mileage, double price, double taxRate, String type) {
        super(vehicleId, brand, model, year, color, mileage, price, taxRate);
        this.type = type;
        totalCars++;
    }

    @Override
    public void calculateResaleValue(){
        // Exponential decay formula used to simulate realistic depreciation over years

        int currentYear = java.time.Year.now().getValue();
        int age = currentYear - year;
        double resaleValue = price * Math.pow((1-annualDepreciation), age);
        System.out.printf("Resale Value: Rs. %.2f\n\n", resaleValue);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: " + type);
    }

    @Override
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

    // overloaded discount with limit
    // Overloading allows applying discount with a safety cap to prevent excessive reduction

    public void applyDiscount(double percentage, double maxLimit) {
        if (percentage >= 0) {
            double discount = price * (percentage / 100);

            if (discount > maxLimit) {
                discount = maxLimit;
            }

            price = price - discount;
            System.out.printf("Discounted Price (with limit): Rs. %.2f\n\n", price);
        }
    }

    @Override
    public void applyTax() {
        price = price * (1 + (taxRate % 100));
        System.out.printf("Price after tax: Rs. %.2f\n\n", price);
    }

}
