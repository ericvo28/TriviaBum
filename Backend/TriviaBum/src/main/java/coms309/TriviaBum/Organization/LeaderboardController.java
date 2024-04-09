package coms309.TriviaBum.Organization;

import coms309.TriviaBum.Users.User;
import coms309.TriviaBum.Users.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
public class LeaderboardController {
    @Autowired
    LeaderboardRepository leaderboardRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    OrganizationRepository organizationRepository;

    @Operation(summary = "Method to get all Leaderboards of every organization")
    @GetMapping(path = "leaderboard")
    List<User> getLeaderboard() { return userRepository.findAllByOrderByCorrectRatioDesc(); }

    @Operation(summary = "Method to get Top 5 players over all organizations")
    @GetMapping(path = "leaderboard/top")
    List<User> getTopPlayers() {
            List<User> topPlayers = userRepository.findTop5ByOrderByCorrectRatioDesc();
            List<User> filledTopPlayers = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            if (i < topPlayers.size()) {
                filledTopPlayers.add(topPlayers.get(i));
            } else {
                filledTopPlayers.add(null); // Add null for remaining positions
            }
        }
        return filledTopPlayers;
    }
    @Operation(summary = "Method to get Top 5 players per organization")
   @GetMapping(path = "leaderboard/top/{orgId}")
    List<User> getOrgTopPlayers(@PathVariable Long orgId) {

        Optional<Organization> organization = organizationRepository.findById(orgId);
        List<User> topPlayers = userRepository.findByOrganizationIdOrderByCorrectRatioDesc(orgId);
        List<User> filledTopPlayers = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            if (i < topPlayers.size()) {
                filledTopPlayers.add(topPlayers.get(i));
            } else {
                filledTopPlayers.add(null); // Add null for remaining positions
            }
        }
        return filledTopPlayers;
    }

    @Operation(summary = "Method to get Top 5 players per organization")
    @GetMapping(path = "leaderboard/top/orgs")
    List<Organization> getOrgTopOrgs() {

        List<Organization> organizations = organizationRepository.findTop5ByOrderByTotalCorrectDesc();
        List<Organization> filledTopOrgs = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            if (i < organizations.size()) {
                filledTopOrgs.add(organizations.get(i));
            } else {
                filledTopOrgs.add(null); // Add null for remaining positions
            }
        }
        return filledTopOrgs;

    }
    @Operation(summary = "Method to get leaderboard of top 5 player's on a user's friendslist")
    @GetMapping(path = "leaderboard/top/friends/{username}")
    List<User> getTop5Friends(@PathParam ("username") String username) {
        String[] userFriends = userRepository.findByPlayerUsername("barfer").getFriendlist().split(" ");
        List<User> userFriendsList = new ArrayList<>();

        for (int i = 0; i < userFriends.length - 1; i++) {
            userFriendsList.add(userRepository.findByPlayerUsername(userFriends[i]));
        }

        return userFriendsList.stream().sorted(Comparator.comparingDouble(User::getCorrectRatio).reversed()).toList();

    }


}
