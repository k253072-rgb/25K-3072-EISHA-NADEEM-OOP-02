package CarMarketPlaceSystem;

abstract public class User {

    // Hierarchical Inheritance: User is parent of Buyer, Seller, Admin
    // This is used to avoid code duplication and promote reuse

    protected int userId;
    protected String name;
    protected String email;
    protected String phone;
    protected String password;
    protected String status;

    public User(int userId, String name, String email, String phone, String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.status = "Active";
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getStatus() {
        return status;
    }

    public String getPassword() {
        return password;
    }

    public boolean login(String email, String password){
        if (this.email.equals(email) && this.password.equals(password)){
            System.out.println("Login Successful: " + name);
            return true;
        }
        else {
            System.out.println("Invalid email or password");
            return false;
        }
    }


    public void logout() {
        System.out.println(name + " logged out successfully");
    }

    public void changePassword(String oldPassword, String newPassword){
        if(this.password.equals(oldPassword)){
            this.password = newPassword;
            System.out.println("Password changed successfully");
        }
        else {
            System.out.println("Invalid password");
        }
    }

    public void displayInfo(){
        System.out.println("ID: " + userId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phone);
        System.out.println("Status: " + status);
    }

}
