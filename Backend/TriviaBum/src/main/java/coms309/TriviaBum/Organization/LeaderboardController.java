package coms309.TriviaBum.Organization;

import coms309.TriviaBum.Organization.*;
import coms309.TriviaBum.Users.User;
import coms309.TriviaBum.Users.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LeaderboardController {

    @Autowired
    LeaderboardRepository leaderboardRepository;
    @Autowired
    UserRepository userRepository;

    @GetMapping(path = "leaderboard")
    List<Leaderboard> getLeaderboard() { return leaderboardRepository.findAll(); }

    @GetMapping(path = "leaderboard/top")
    List<User> getTopPlayers() {

    return userRepository.findTop5ByOrderByCorrectRatioDesc();

    }


}
