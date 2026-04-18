package CarMarketPlaceSystem;

public class Message {

    // Hierarchical Inheritance: Message is parent of ImageMessage, NormalMessage
    // This is used to avoid code duplication and promote reuse

    private int messageId;
    private Buyer sender; // aggregation

    // Aggregation is used because sender and receiver exist independently of Message

    private Seller receiver;
    private String date;
    private boolean status;

    //getters
    public int getMessageId(){
        return messageId;
    }

    public Seller getReceiver(){
        return receiver;
    }

    public Buyer getSender(){return sender;}

    public boolean getStatus(){return status;}

    //parameterized constructor
    Message(int messageId, Buyer sender, Seller receiver, String date){
        this.messageId = messageId;
        this.sender = sender;
        this.receiver = receiver;
        this.date = date;
        this.status = false;
    }

    public void sendMessage() {
        System.out.println("Message sent successfully!");
    }

    public static void deleteMessage(int messageId) {
        MarketPlace.deleteMessage(messageId);
    }

    public void markAsRead(){
        // Status flag used instead of deleting message to preserve chat history

        this.status = true;
    }

    public void displayMessageInfo(){
        System.out.println("--------Message Information--------");
        System.out.println("Message Id: " + messageId);
        System.out.println("Sender: " + sender.getName());
        System.out.println("Receiver: " + receiver.getName());
        System.out.println("Date sent: " + date);
        System.out.println("Status (Read (T) / Unread (F): " + status);
    }

}