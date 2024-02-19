package User;

public class StandardUser extends User{

    Boolean admin = false;
    String username;
    String password;

    StandardUser(String username, String password) {
        this.username = username;
        this.password = password;
    }

}
