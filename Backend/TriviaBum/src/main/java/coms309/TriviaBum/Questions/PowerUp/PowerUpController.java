package coms309.TriviaBum.Questions.PowerUp;

import coms309.TriviaBum.Questions.PowerUp.PowerUpRepository;
import coms309.TriviaBum.Users.User;
import coms309.TriviaBum.Users.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@RestController
public class PowerUpController {
    @Autowired
    PowerUpRepository powerUpRepository;
    @Autowired
    UserRepository userRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

//    @Operation(summary = "Method to get all powerups")
//    @GetMapping(path = "powerups")
//    List<Powerup> getAllPowerups(){
//        return powerUpRepository.findAll();
//    }

    @Operation(summary = "Method to get all powerups from user")
    @GetMapping(path = "powerups/{user}")
    String getUserPowerups(@PathVariable String user){
        User user1 = userRepository.findByPlayerUsername(user);
        if (user1.getPowerup() == null){
            return "0%3A0%3A0%3A";
        }
        else{
            return(Integer.toString(user1.getPowerup().getDoublePointsCount()) + "%3A" +
                    Integer.toString(user1.getPowerup().getTimeFreezeCount()) + "%3A"
                    + Integer.toString(user1.getPowerup().getTrollCount()));
        }
    }


    @Operation(summary = "Method to give a user a new powerup")
    @PostMapping(path = "powerup/new/{user}")
    String PostPowerupByPath(@PathVariable String user){

        User user1 = userRepository.findByPlayerUsername(user);
        if (user1.getPowerup() == null){
            user1.setPowerup(new Powerup());
            userRepository.save(user1);
            return "new powerup table generated";
        //working on fixing case for adding a new powerup and creating a new table
        }
        else {
            Random ran = new Random();
            int i = ran.nextInt(3) + 1;
            if (i == 1) {
                user1.getPowerup().setTimeFreezeCount(user1.getPowerup().getTimeFreezeCount() + 1);
            }
            if (i == 2) {
                user1.getPowerup().setDoublePointsCount(user1.getPowerup().getTimeFreezeCount() + 1);
            }
            if (i == 3) {
                user1.getPowerup().setTrollCount(user1.getPowerup().getTimeFreezeCount() + 1);
            }
            userRepository.save(user1);
            return "existing powerup table altered";
        }

    }


    @Operation(summary = "Method to edit all powerups from a user")
    @PutMapping(path = "powerups/{user}/{freeze}/{x2}/{troll}")
    String EdutUserPowerups(@PathVariable String user, @PathVariable int freeze,
                            @PathVariable int x2,@PathVariable int troll){
        //finish writing code to delete powerup. Need to check if powerup exists, then clear it
        //then save the user and return success, make failure case as well
        User temp = userRepository.findByPlayerUsername(user);
        if (temp.getPowerup() == null){
            return failure;
        }
        temp.getPowerup().setDoublePointsCount(x2);
        temp.getPowerup().setTimeFreezeCount(freeze);
        temp.getPowerup().setTrollCount(troll);

        userRepository.save(temp);
        return success;
    }

    @Operation(summary = "Method to delete all powerups from a user (set all to 0)")
    @DeleteMapping(path = "powerups/{user}")
    String deleteUserPowerups(@PathVariable String user){
        //finish writing code to delete powerup. Need to check if powerup exists, then clear it
        //then save the user and return success, make failure case as well
        User temp = userRepository.findByPlayerUsername(user);
        if (temp.getPowerup() == null){
            return failure;
        }
        temp.getPowerup().setTrollCount(0);
        temp.getPowerup().setDoublePointsCount(0);
        temp.getPowerup().setTimeFreezeCount(0);

        userRepository.save(temp);
        return success;
    }

    @Operation(summary = "Method to delete (use) a freeze powerup from a user")
    @DeleteMapping(path = "powerups/freeze/{user}")
    String deleteFreezePowerup(@PathVariable String user){
        User temp = userRepository.findByPlayerUsername(user);
        if (temp.getPowerup().getTimeFreezeCount() <= 0){
            return failure;
        }
        temp.getPowerup().setTimeFreezeCount(temp.getPowerup().getTimeFreezeCount() - 1);

        userRepository.save(temp);
        return success;
    }

    @Operation(summary = "Method to delete (use) a double points powerup from a user")
    @DeleteMapping(path = "powerups/double/{user}")
    String deleteDoublePointsPowerup(@PathVariable String user){
        User temp = userRepository.findByPlayerUsername(user);
        if (temp.getPowerup().getDoublePointsCount() <= 0){
            return failure;
        }
        temp.getPowerup().setDoublePointsCount(temp.getPowerup().getDoublePointsCount() - 1);

        userRepository.save(temp);
        return success;
    }

    @Operation(summary = "Method to delete (use) a troll powerup from a user")
    @DeleteMapping(path = "powerups/troll/{user}")
    String deleteTrollPowerups(@PathVariable String user){
        User temp = userRepository.findByPlayerUsername(user);
        if (temp.getPowerup().getTrollCount() <= 0){
            return failure;
        }
        temp.getPowerup().setTrollCount(temp.getPowerup().getTrollCount() - 1);

        userRepository.save(temp);
        return success;
    }
}
