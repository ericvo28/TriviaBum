package coms309.TriviaBum.Organization;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;


public interface OrganizationRepository extends JpaRepository<Organization, Long> {

}
