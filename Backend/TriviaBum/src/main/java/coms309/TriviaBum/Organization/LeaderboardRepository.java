package coms309.TriviaBum.Organization;

import coms309.TriviaBum.Users.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaderboardRepository extends JpaRepository<Leaderboard, Long> {
    List<Leaderboard> findTop5ByOrderByScoreDesc();
}
