package CarMarketPlaceSystem;

public abstract class Vehicle {

    // Hierarchical Inheritance: Vehicle is parent of Car and Bike
    // This is used to avoid code duplication and promote reuse
    // Multilevel Inheritance: Vehicle -> Car -> Electric Car
    // This allows extending functionality step-by-step

    protected int vehicleId;
    protected String brand;
    protected String model;
    protected int year;
    protected String color;
    protected double mileage;
    protected double price;
    protected double taxRate;

    public Vehicle(int vehicleId, String brand, String model, int year, String color, double mileage, double price, double taxRate) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.mileage = mileage;
        this.price = price;
        this.taxRate = taxRate;
    }

    // setters
    public void setPrice(double price){
        this.price = price;
    }

    public void setMileage(double mileage){
        this.mileage = mileage;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    //getters
    public int getVehicleId(){return vehicleId;}

    public String getBrand(){return brand;}

    public String getModel(){return model;}

    public int getYear(){return year;}

    public String getColor(){return color;}

    public double getPrice(){
        return price;
    }

    public double getMileage(){
        return mileage;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void displayInfo(){
        System.out.println("--------Information--------");
        System.out.println("ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year of Manufacture: " + year);
        System.out.println("Color: " + color);
        System.out.println("Mileage: " + mileage);
        System.out.println("Price: Rs. " + price);
        System.out.println();
    }

    // overloading

    public void updatePrice(double newPrice){
        price = newPrice;
    }

    // overloaded method with discount
    public void updatePrice(double newPrice, double discountPercentage) {
        double discount = newPrice * (discountPercentage / 100);
        price = newPrice - discount;
    }

    abstract void calculateResaleValue();

    // Nested Class (Member Inner class)
    public class Engine {
        private int horsepower;

        public Engine(int horsepower) {
            this.horsepower = horsepower;
        }

        public void displayEngine() {
            System.out.println("Engine Horsepower: " + horsepower);
        }
    }
}
