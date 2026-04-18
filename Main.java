package CarMarketPlaceSystem;

public class Main {
    public static void main(String[] args) {

        // Member Inner class of Engine

        Vehicle v1 = new Car(1, "Toyota", "Corolla", 2020, "White", 15, 3000000, 0.1, "Auto");

        Vehicle.Engine engine = v1.new Engine(150);
        engine.displayEngine();

        // Anonymous class is used to provide a one-time implementation without creating a separate subclass

        Vehicle v2 = new Vehicle(1, "Toyota", "Corolla", 2020, "White", 15, 3000000, 0.1) {
            @Override
            void calculateResaleValue() {
                int currentYear = java.time.Year.now().getValue();
                int age = currentYear - year;
                double resaleValue = price * Math.pow((1 - 0.1), age);
                System.out.printf("Resale Value: Rs. %.2f\n\n", resaleValue);
            }
        };
        v2.calculateResaleValue();

        // Data store (Generic Class) usage with custom objects

        DataStore<Car> carStore = new DataStore<>();
        carStore.add(new Car(1, "Toyota", "Corolla", 2020, "White", 15, 3000000, 0.1, "Auto"));
        carStore.add(new Car(2, "Honda", "Civic", 2021, "Black", 12, 3500000, 0.1, "Manual"));

        // Searching
        Car found = carStore.search(carStore.getAll().get(0));

        // Swapping
        carStore.swap(0, 1);

        // Sorting
        carStore.sort((c1, c2) -> Double.compare(c1.getPrice(), c2.getPrice()));

        // MarketPlace object
        MarketPlace m = new MarketPlace();

        Buyer b1 = new Buyer(111, "Fatima", "fatima999@gmail.com", "0312-2345-321", "fatima1234", "   Gulshan e Iqbal");

        b1.displayInfo();

        Admin a1 = new Admin(1001, "Eisha Nadeem", "eishanadeem21@gmail.com", "0334-1234-567", "Fast1234", "Manager");

        m.registerBuyer(b1);
        a1.removeBuyer(b1);


        Seller s1 = new Seller(201, "Aisha", "aisha21@gmail.com", "0321-1298-188", "aisha234", 4.5);
        m.registerSeller(s1);

        Advertisement ad1 = new NormalAd(112, v1, s1, "15-4-26", 400, "20-4-26", 100, 3 );

        s1.postAd(ad1);
        m.addAd(ad1);
        a1.approveListing(ad1);

        b1.sendTextMessage(1, s1, "Hello", "Is this available?");
        s1.viewMessage(1);

        Payment p1 = new CreditCardPayment(345, b1, s1, v1, 3000000, "16-4-26", "7d4a8e2b ", "Easy Paisa", "4111 1111 1111 1111", "Fatima", "31-12-28");

        p1.processPayment();

        Car c1 = new Car(312, "Toyota","Corola", 2000, "Black", 15.5 ,2000000, 0.12, "Sedan");

        c1.applyDiscount(10);
        c1.applyTax();


    }
}