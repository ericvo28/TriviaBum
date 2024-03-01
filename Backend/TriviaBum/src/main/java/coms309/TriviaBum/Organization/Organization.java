package coms309.TriviaBum.Organization;


import jakarta.persistence.*;

import coms309.TriviaBum.Users.User;
import coms309.TriviaBum.Users.UserRepository;


import java.util.ArrayList;
import java.util.List;

@Entity

public class Organization {


    @Id
    @GeneratedValue
    private int orgid;

    @OneToMany
    private List<User> user;
    private String orgName;

    public Organization(int id, String orgName) {
        this.orgid = id;
        this.orgName = orgName;
        user = new ArrayList<>();

    }

    public Organization() {
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getOrganization() {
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
