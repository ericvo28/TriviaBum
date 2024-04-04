package coms309.TriviaBum.Organization;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


public interface OrganizationRepository extends JpaRepository<Organization, Long> {

    @Query(value = "SELECT o.orgid, o.org_name, SUM(u.total_correct) AS total_correct_sum " +
            "FROM organization o " +
            "JOIN user u ON o.orgid = u.organization_id " +
            "GROUP BY o.orgid, o.org_name " +
            "ORDER BY total_correct_sum DESC " +
            "LIMIT 5", nativeQuery = true)
    List<Object[]> findTop5ByOrderByTotalCorrectDesc();

}
