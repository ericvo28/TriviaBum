package coms309.TriviaBum.Organization;

import coms309.TriviaBum.Organization.*;
import coms309.TriviaBum.Users.User;
import coms309.TriviaBum.Users.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LeaderboardController {

    @Autowired
    LeaderboardRepository leaderboardRepository;
    @Autowired
    UserRepository userRepository;
    @Operation(summary = "Method to get all Leaderboards of every organization")
    @GetMapping(path = "leaderboard")
    List<Leaderboard> getLeaderboard() { return leaderboardRepository.findAll(); }

    @Operation(summary = "Method to get Top 5 players over all organizations")
    @GetMapping(path = "leaderboard/top")
    List<User> getTopPlayers() {

    return userRepository.findTop5ByOrderByCorrectRatioDesc();

    }


}
