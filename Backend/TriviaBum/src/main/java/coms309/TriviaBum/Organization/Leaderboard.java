package coms309.TriviaBum.Organization;


import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;

import coms309.TriviaBum.Users.User;
import coms309.TriviaBum.Users.UserRepository;
import java.util.List;

@Entity
public class Leaderboard {

    @Autowired
    private LeaderboardRepository leaderboardRepository;
}


    public List<Leaderboard> getTop5Players() {
        return LeaderboardRepository.findTop5ByOrderByScoreDesc();
}
