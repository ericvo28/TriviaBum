package coms309.TriviaBum.Users;

import coms309.TriviaBum.Organization.Organization;
import coms309.TriviaBum.Organization.OrganizationRepository;
import coms309.TriviaBum.Users.User;
import coms309.TriviaBum.Users.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
public class UserController {

    @Autowired
    UserRepository userRepository;
    @Autowired
    OrganizationRepository organizationRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "users")
    List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @PostMapping(path = "users/post/{username}/{password}")
    User PostUserByPath(@PathVariable String username, @PathVariable String password) {
        User newUser = new User(username, password);
        return userRepository.save(newUser);

    }

    @GetMapping(path = "users/{username}")
    User GetUserByPath(@PathVariable String username) {
        List<User> userList = userRepository.findAll();
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getPlayerUsername().equals(username)) {
                return userList.get(i);
            }
        }
        return null;
    }

    @PutMapping("users/{id}")
    Optional<User> updateUser(@PathVariable Long id, @RequestBody User request) {
        if (userRepository.findById(id) == null) {
            return null;
        }

        double totalCorrect = request.getTotalCorrect();
        double totalQuestions = request.getTotalQuestions();

        request.setCorrectRatio(totalCorrect / totalQuestions);

        userRepository.save(request);
        return userRepository.findById(id);
    }

    @DeleteMapping(path = "users/{id}")
    String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return success;
    }

    @GetMapping(path = "users/{username}/totalquestions")
    int GetTotalQuestions(@PathVariable String username) {

        List<User> userList = userRepository.findAll();
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getPlayerUsername().equals(username)) {
                return userList.get(i).getTotalQuestions();
            }
        }
        return 0;
    }

    @GetMapping(path = "users/{username}/totalcorrect")
    int GetTotalCorrect(@PathVariable String username) {
        List<User> userList = userRepository.findAll();
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getPlayerUsername().equals(username)) {
                return userList.get(i).getTotalCorrect();
            }
        }
        return 0;

    }

    @GetMapping(path = "users/{username}/currenstreak")
    int GetCurrentStreak(@PathVariable String username) {
        List<User> userList = userRepository.findAll();
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getPlayerUsername().equals(username)) {
                return userList.get(i).getCurrentStreak();
            }
        }
        return 0;

    }

    @GetMapping(path = "users/{username}/longeststreak")
    int GetLongestStreak(@PathVariable String username) {
        List<User> userList = userRepository.findAll();
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getPlayerUsername().equals(username)) {
                return userList.get(i).getLongestStreak();
            }
        }
        return 0;

    }

    @GetMapping(path = "users/{username}/correctratio")
    double GetCorrectRatio(@PathVariable String username) {
        List<User> userList = userRepository.findAll();
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getPlayerUsername().equals(username)) {
                return userList.get(i).getCorrectRatio();
            }
        }
        return 0;

    }

    @PutMapping(path = "userorg/{userId}/{newOrgId}")
    public User setUserOrganization(@PathVariable Long userId, @PathVariable Long newOrgId) {
        // Retrieve the user by ID
        Optional<User> optionalUser = userRepository.findById(userId);

            User user = optionalUser.get();

            // Retrieve the organization by ID
            Optional<Organization> optionalOrganization = organizationRepository.findById(newOrgId);
            if (optionalOrganization.isPresent()) {
                Organization newOrganization = optionalOrganization.get();

                // Update user's organization
                user.setOrganization(newOrganization);

                // Save the updated user entity
                return userRepository.save(user);
            }

        return user;
    }
    @GetMapping(path = "userorg/{username}")
    Organization getOrganization(@PathVariable String username) {
        List<User> userList = userRepository.findAll();
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getPlayerUsername().equals(username)) {
                return userList.get(i).getOrganization();
            }
        }
        return null;
    }
}
