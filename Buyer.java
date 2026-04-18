package CarMarketPlaceSystem;

import java.util.ArrayList;

public class Buyer extends User {

    // Buyer inherits from User because a buyer is a type of system user

    private String address;

    // ArrayList is used to allow dynamic addition/removal of favourites instead of fixed-size array
    ArrayList<Car> favouriteCars = new ArrayList<>();
    private int favouriteCount;

    public Buyer(int userId, String name, String email, String phone, String password, String address) {
        super(userId, name, email, phone, password);
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public ArrayList<Car> getFavouriteCars() {
        return favouriteCars;
    }

    public int getFavouriteCount() {
        return favouriteCount;
    }



    public void saveFavourite(Car car) {
        // Limit is enforced to avoid excessive memory usage and simulate app constraints
        if (favouriteCount < 10) {
            favouriteCars.add(car);
            favouriteCount++;
            System.out.println("Car saved as favourite");
        } else {
            System.out.println("Maximum limit has been reached");
        }
    }

    // buyer can send both text and image message

    public void sendTextMessage(int messageId, Seller receiver, String date, String content) {
        Message message = new TextMessage(messageId, this, receiver, date, content);
        MarketPlace.addMessage(message);
    }

    public void sendImageMessage(int messageId, Seller receiver, String date, String imageName) {
        Message message = new ImageMessage(messageId, this, receiver, date, imageName);
        MarketPlace.addMessage(message);
    }

}