package CarMarketPlaceSystem;

public class ImageMessage extends Message{

    //Hierarchical Inheritance ( ImageMessage and TextMessage both extends Message)

    private String imageName;

    public ImageMessage(int messageId, Buyer sender, Seller receiver, String date, String imageName) {
        super(messageId, sender, receiver, date);
        this.imageName = imageName;
    }

    @Override
    public void displayMessageInfo() {
        super.displayMessageInfo();
        System.out.println("Image: " + imageName);
    }

    public void displayMessage(){
        System.out.println("Image sent: " + imageName);
    }

}
