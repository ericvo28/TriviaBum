package coms309.TriviaBum.Organization;


import jakarta.persistence.*;
import coms309.TriviaBum.Organization.OrganizationRepository;
import coms309.TriviaBum.Users.User;
import coms309.TriviaBum.Users.UserRepository;
import java.util.ArrayList;
import java.util.List;

@Entity

public class Organization {

    @OneToMany//(mappedBy = "organization") -> creates some sort of recursion error
    public List<User> user;
    private String orgName;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int orgid;

    public Organization(String orgName) {

        this.orgName = orgName;
        this.user = new ArrayList<>();

    }

    public Organization() {

    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setId(int id) {
        this.orgid = id;
    }

    public int getId() {
        return orgid;
    }

    public void addUser(User user) {
        this.user.add(user);
    }
}
