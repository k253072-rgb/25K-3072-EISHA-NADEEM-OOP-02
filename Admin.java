package CarMarketPlaceSystem;

public class Admin extends User{

    // Admin inherits from User because an Admin is a type of system user

    private String role;

    public Admin(int userId, String name, String email, String phone, String password, String role) {
        super(userId, name, email, phone, password);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void removeSeller(Seller s){
        int id = s.getUserId();
        MarketPlace.getSellers().remove(s);
        System.out.println("Seller " + id + " removed successfully");
    }

    public void removeBuyer(Buyer b){
        int id = b.getUserId();
        MarketPlace.getBuyers().remove(b);
        System.out.println("Buyer " + id + " removed successfully");
    }

    public void approveListing(Advertisement ad){
        if(ad != null){
            ad.setStatus("Approved");
            System.out.println("Ad has been approved");
        }
    }

    public void removeListing(Advertisement ad){
        if(ad != null){
            ad.setStatus("Removed");
            System.out.println("Ad has been Removed");
        }
    }
}
