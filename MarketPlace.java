package CarMarketPlaceSystem;

import java.util.ArrayList;
import java.util.Iterator;

public class MarketPlace {

    // MarketPlace class stores and manages all Buyers, Sellers, Ads, and Messages
    // Used ArrayList instead of array because number of buyers/sellers/messages/ads is dynamic and not known in advance
    // Static collections are used so that all MarketPlace objects share the same system data
    // This simulates a centralized database without actually using one

    private final String companyName = "Car Marketplace";

    private static ArrayList<Buyer> buyers = new ArrayList<>();
    private static ArrayList<Seller> sellers = new ArrayList<>();
    private static ArrayList<Advertisement> ads = new ArrayList<>();
    private static ArrayList<Message> messages = new ArrayList<>();

    private static int buyerCount = 0;
    private static int sellerCount = 0;
    private static int adCount = 0;
    private static int messageCount = 0;

    public String getCompanyName() {
        return companyName;
    }

    public static ArrayList<Buyer> getBuyers() {
        return buyers;
    }

    public static ArrayList<Seller> getSellers() {
        return sellers;
    }

    public static ArrayList<Advertisement> getAdvertisements() {
        return ads;
    }

    public static ArrayList<Message> getMessages() {
        return messages;
    }

    public static int getBuyerCount() {
        return buyerCount;
    }

    public static int getSellerCount() {
        return sellerCount;
    }

    public static int getAdCount() {
        return adCount;
    }

    public static int getMessageCount() {
        return messageCount;
    }

    public void registerSeller(Seller s) {
        sellers.add(s);
        sellerCount++;
        System.out.println("Seller registered successfully.");
    }

    public void registerBuyer(Buyer b) {
        buyers.add(b);
        buyerCount++;
        System.out.println("Buyer registered successfully.");
    }

    // Linear search is used because data size is expected to be small.
    // A HashMap could be used for faster lookup, but ArrayList keeps implementation simple.

    public static Buyer loginBuyer(String email, String password) {

        for (Buyer b : buyers) {

            if (b.getEmail().equalsIgnoreCase(email)) {

                if (b.getPassword().equals(password)) {
                    System.out.println("Buyer logged in successfully.");
                    return b;
                } else {
                    System.out.println("Incorrect password.");
                    return null;
                }
            }
        }

        System.out.println("Buyer not found.");
        return null;
    }

    public static Seller loginSeller(String email, String password) {

        for (Seller s : sellers) {

            if (s.getEmail().equalsIgnoreCase(email)) {

                if (s.getPassword().equals(password)) {
                    System.out.println("Seller logged in successfully.");
                    return s;
                } else {
                    System.out.println("Incorrect password.");
                    return null;
                }
            }
        }

        System.out.println("Seller not found.");
        return null;
    }

    public static void addAd(Advertisement ad){
        if(ad == null){
            System.out.println("Invalid Ad!");
            return;
        }
        ads.add(ad);
        adCount++;
    }

    public static void addMessage(Message m) {
        messages.add(m);
    }

    // Iterator is used instead of for each loop to safely remove elements during traversal

    public static void deleteMessage(int messageId) {

        Iterator<Message> it = messages.iterator();

        while(it.hasNext()){
            Message m = it.next();

            if(m.getMessageId() == messageId){
                it.remove();
                System.out.println("Message deleted successfully");
                return;
            }
        }

        System.out.println("Message not found.");
    }

    public static Message findMessageById(int messageId){
        for(Message m : messages) {
            if (m.getMessageId() == messageId) {
                return m;
            }
        }
        return null;
    }

    // 2. Static nested inner class
    public static class Logger {
        public static void log(String message) {
            System.out.println("[LOG]: " + message);
        }
    }

    // 3. Local Inner Class
    // Static nested class used because logging is a utility function
    // and does not depend on any instance of MarketPlace

    public void generateReport() {

        class Report {
            public void show() {
                System.out.println("Total Buyers: " + buyerCount);
                System.out.println("Total Sellers: " + sellerCount);
            }
        }

        Report r = new Report();
        r.show();
    }

}
