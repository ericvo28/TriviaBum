package coms309.TriviaBum.Users;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProfileController {

    @Autowired
    UserRepository userRepository;
    @Autowired
    ProfileRepository profileRepository;

    @Operation(summary = "Method to get user linked to this profile")
    @GetMapping(path = "profile/{username}")
    User getUser(@PathVariable String username) {
        Profile profile = profileRepository.findByUser(userRepository.findByPlayerUsername(username));

        return profile.getUser();
    }

    @Operation(summary = "Method to get user profile image")
    @GetMapping(path = "profile/pfp/{username}")
    String getProfileImageUrl(@PathVariable String username) {
        Profile profile = profileRepository.findByUser(userRepository.findByPlayerUsername(username));

        return profile.getProfileImageUrl();
    }

    @Operation(summary = "Method to set profile image")
    @PutMapping(path = "profile/pfp/{username}")
    void setProfileImageUrl(@PathVariable String username, @RequestBody String profileurl) {
        Profile profile = profileRepository.findByUser(userRepository.findByPlayerUsername(username));

        profile.setProfileImageUrl(profileurl);
        profileRepository.save(profile);

    }

    @Operation(summary = "Method to get user bio linked to this profile")
    @GetMapping(path = "profile/{username}/bio")
    String getUserBio(@PathVariable String username) {
        Profile profile = profileRepository.findByUser(userRepository.findByPlayerUsername(username));

        return profile.getUserBio();
    }

    @Operation(summary = "Method to set profile image")
    @PutMapping(path = "profile/{username}/bio")
    void setUserBio(@PathVariable String username, @RequestBody String userbio) {
        Profile profile = profileRepository.findByUser(userRepository.findByPlayerUsername(username));

        profile.setUserBio(userbio);
        profileRepository.save(profile);

    }

    @Operation(summary = "Method to get user bio linked to this profile")
    @GetMapping(path = "profile/{username}/fullname")
    String getUserFullName(@PathVariable String username) {
        Profile profile = profileRepository.findByUser(userRepository.findByPlayerUsername(username));

        return profile.getFullName();
    }

    @Operation(summary = "Method to set profile image")
    @PutMapping(path = "profile/{username}/fullname")
    void setUserFullName(@PathVariable String username, @RequestBody String fullName) {
        Profile profile = profileRepository.findByUser(userRepository.findByPlayerUsername(username));

        profile.setFullName(fullName);
        profileRepository.save(profile);

    }

}
