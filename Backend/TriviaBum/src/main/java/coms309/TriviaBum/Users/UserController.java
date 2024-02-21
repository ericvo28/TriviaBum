package coms309.TriviaBum.Users;

//import onetoone.Laptops.Laptop;
//import onetoone.Laptops.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
public class UserController {

    @Autowired
    UserRepository userRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/users")
    List<User> getAllUsers(){
        return userRepository.findAll();
    }

    @PostMapping(path = "/users/post/{username}/{password}")
    User PostUserByPath( @PathVariable String username, @PathVariable String password){
        User newUser = new User(1, username, password);
        return userRepository.save(newUser);
    }

    @GetMapping(path = "/users/{username}")
    User GetUserByPath(@PathVariable String username){
        List<User> userList = userRepository.findAll();
        for(int i = 0; i < userList.size(); i++){
            if(userList.get(i).getPlayerUsername().equals(username)){
                return userList.get(i);
            }
        }
        return null;
    }

    @PutMapping("/users/{id}")
    Optional<User> updateUser(@PathVariable Long id, @RequestBody User request){
        if(userRepository.findById(id) == null){
            return null;
        }
        userRepository.save(request);
        return userRepository.findById(id);
    }   

    /*
    @PutMapping("/users/{userId}/laptops/{laptopId}")
    String assignLaptopToUser(@PathVariable int userId,@PathVariable int laptopId){
        User user = userRepository.findById(userId);
        Laptop laptop = laptopRepository.findById(laptopId);
        if(user == null || laptop == null)
            return failure;
        laptop.setUser(user);
        user.setLaptop(laptop);
        userRepository.save(user);
        return success;
    }
    */

    @DeleteMapping(path = "/users/{id}")
    String deleteUser(@PathVariable Long id){
        userRepository.deleteById(id);
        return success;
    }
}
