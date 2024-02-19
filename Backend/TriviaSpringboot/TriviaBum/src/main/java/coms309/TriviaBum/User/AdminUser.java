package User;

public class AdminUser extends User {
    Boolean admin = true;
    String username;
    String password;

    AdminUser(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
