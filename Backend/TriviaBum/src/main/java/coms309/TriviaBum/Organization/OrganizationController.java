package coms309.TriviaBum.Organization;

import coms309.TriviaBum.Organization.Organization;
import coms309.TriviaBum.Organization.OrganizationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class OrganizationController {
    @Autowired
    OrganizationRepository organizationRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "organizations")
    List<Organization> getAllOrganizations(){
        return organizationRepository.findAll();
    }

    @PostMapping(path = "organizations/post/{organizationname}/")
    Organization PostOrganizationByPath( @PathVariable String organizationname){
        Organization newOrganization = new Organization(1, organizationname);

        return organizationRepository.save(newOrganization);

    }

    @GetMapping(path = "organizations/{organizationname}")
    Organization GetOrganizationByPath(@PathVariable String organizationname){
        List<Organization> organizationList = organizationRepository.findAll();
        for(int i = 0; i < organizationList.size(); i++){
            if(organizationList.get(i).getOrganization().equals(organizationname)){
                return organizationList.get(i);
            }
        }
        return null;
    }

    @PutMapping("organizations/{id}")
    Optional<Organization> updateOrganization(@PathVariable Long id, @RequestBody Organization request){
        if(organizationRepository.findById(id) == null){
            return null;
        }
        organizationRepository.save(request);
        return organizationRepository.findById(id);
    }

    @DeleteMapping(path = "organizations/{id}")
    String deleteOrganization(@PathVariable Long id){
        organizationRepository.deleteById(id);
        return success;
    }




}
