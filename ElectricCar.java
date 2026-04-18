package CarMarketPlaceSystem;

public class ElectricCar extends Car {

    // Multilevel Inheritance (Electric Cra -> Car -> Vehicle)

    private double batteryCapacity;  //(kWh)
    private double chargingTime;     //(hours)
    private final double efficiency;       //(km per kWh)
    private double batteryHealth;    //(%)
    private double batteryLevel;

    public ElectricCar(int vehicleId, String brand, String model, int year, String color, double mileage,
                       double price, double batteryCapacity, double chargingTime, double efficiency, double batteryHealth, double batteryLevel, double taxRate) {
        super(vehicleId, brand, model, year, color, mileage, price, taxRate, "Electric");
        this.batteryCapacity = batteryCapacity;
        this.chargingTime = chargingTime;
        this.efficiency = efficiency;
        this.batteryHealth = batteryHealth;

        // Validation ensures battery level remains within realistic bounds (0–100%)
        if(batteryLevel >= 0 && batteryLevel <= 100) {
            this.batteryLevel = batteryLevel;
        } else {
            this.batteryLevel = 0;       //default value
        }
    }

    @Override
    public void calculateResaleValue(){
        int currentYear = java.time.Year.now().getValue();
        int age = currentYear - year;

        // Electric car specific depreciation rates
        // Different depreciation rates used to reflect faster value drop in early years

        double initialRate = 0.25; // 25% for first 3 years
        double laterRate = 0.12;   // 12% after 3 years

        double resaleValue = price;
        for(int i = 0; i < age; i++){
            if(i < 3) {
                resaleValue *= (1 - initialRate);
            } else {
                resaleValue *= (1 - laterRate);
            }
        }
        resaleValue *= (batteryHealth / 100);
        System.out.printf("Electric Car " + vehicleId + " Resale Value: Rs. %.2f\n\n", resaleValue);
    }

    public void chargeBattery(){
        batteryLevel = 100;
        System.out.println("Battery charged to 100%");
    }

    public void calculateRange(){
        double range = batteryCapacity * efficiency * (batteryHealth/100) * (batteryLevel/100);
        System.out.printf("Electric Car " + vehicleId + " Range: %.2f\n\n", range);
    }

    public void displayInfo(){
        super.displayInfo();
        System.out.println("Battery Capacity: " + batteryCapacity);
        System.out.println("Charging time: " + chargingTime);
        System.out.println("Efficiency: " + efficiency);
        System.out.println("Battery Health: " + batteryHealth);
        System.out.println("Battery level: " + batteryLevel);
    }

    public void checkBatteryHealth(){
        System.out.println("Battery Health: " + batteryHealth);
    }
}
