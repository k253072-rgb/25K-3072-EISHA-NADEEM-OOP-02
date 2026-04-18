package CarMarketPlaceSystem;

public class TextMessage extends Message{

    //Hierarchical Inheritance ( ImageMessage and TextMessage both extends Message)

    private String content;

    public TextMessage(int messageId, Buyer sender, Seller receiver, String date, String content) {
        super(messageId, sender, receiver, date);
        this.content = content;
    }

    @Override
    public void displayMessageInfo() {
        super.displayMessageInfo();
        System.out.println("Message content: " + content);
    }

    public void displayMessage(){
        System.out.println("Text: " + content);
    }

}
