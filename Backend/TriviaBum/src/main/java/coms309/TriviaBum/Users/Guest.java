package coms309.TriviaBum.Users;

import java.util.Random;

public class Guest {

    String username;
    Boolean admin = false;
    Random rand = new Random();

    Guest(){
        int guestCode = rand.nextInt(1000);
        username = ("Guest-" + guestCode);
    }


}
