package CarMarketPlaceSystem;

import java.util.Scanner;

public class Seller extends User implements MessageServices{

    // Seller inherits from User because a seller is a type of system user
    // Seller implements MessageServices for viewing and sending message according to different situations

    Scanner sc = new Scanner(System.in);

    private double rating;

    public Seller(int userId, String name, String email, String phone, String password, double rating) {
        super(userId, name, email, phone, password);
        this.rating = rating;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void postAd(Advertisement ad) {
        MarketPlace.addAd(ad);
    }

    // Ownership check ensures seller can only modify their own ads
    public void updateAd(Advertisement ad) {

        if(ad.getSeller() != this){
            System.out.println("You cannot update this ad");
            return;
        }
        int choice;
        do {
            System.out.println("1. Cars Mileage \n2. Car Price \n3. Ad charges \n4. Expiry date");
            System.out.print("What do you want to update: ");
            choice = sc.nextInt();
            switch (choice) {
                // Menu-driven approach used for flexibility instead of creating multiple update methods
                case 1:
                    System.out.print("Enter updated mileage: ");
                    double newMileage = sc.nextDouble();
                    ad.getVehicle().setMileage(newMileage);
                    System.out.println("Mileage updated.");
                    break;
                case 2:
                    System.out.println("Enter updated car price: ");
                    double newPrice = sc.nextDouble();
                    ad.getVehicle().setPrice(newPrice);
                    System.out.println("Car Price updated.");
                    break;
                case 3:
                    System.out.println("Enter updated ad price: ");
                    double adPrice = sc.nextDouble();
                    ad.setPrice(adPrice);
                    System.out.println("Ad price updated.");
                    break;
                case 4:
                    System.out.println("Enter updated expiry date: ");
                    sc.nextLine();
                    String expiryDate = sc.nextLine();
                    ad.setExpiryDate(expiryDate);
                    System.out.println("Expiry Date updated.");
                    break;
                case 5:
                    System.out.println("Exiting the menu");
                    break;
                default:
                    System.out.println("Invalid choice. Please Try Again");
            }
        } while (choice != 5);
    }

    public void viewMyAds() {
        if (MarketPlace.getAdCount() == 0) {
            System.out.println("No Ads posted yet.");
            return;
        }
        for (Advertisement ad : MarketPlace.getAdvertisements()) {

            if (ad != null && ad.getSeller() == this) {
                ad.displayDetails();
            }
        }
    }

    @Override
    public void viewMessage(int messageId){
        Message m = MarketPlace.findMessageById(messageId);
        if(m == null){
            System.out.println("No messages found");
            return;
        }
        if(m.getReceiver() == this){
            m.displayMessageInfo();
        }
        else{
            System.out.println("This message does not belong to you.");
        }
    }

    @Override
    public void sendMessage(Message m){
        MarketPlace.addMessage(m);
    }

    public void markMessageAsRead(int messageId){
        Message m = MarketPlace.findMessageById(messageId);

        if(m == null){
            System.out.println("Message not found");
            return;
        }

        if(m.getReceiver() == this){
            m.markAsRead();
            System.out.println("Message marked as read.");
        } else {
            System.out.println("This message is not yours.");
        }
    }
}
