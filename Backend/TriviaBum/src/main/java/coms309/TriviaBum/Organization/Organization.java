package coms309.TriviaBum.Organization;


import jakarta.persistence.*;

import coms309.TriviaBum.Users.User;
import coms309.TriviaBum.Users.UserRepository;


import java.util.List;

@Entity

public class Organization {


    @Id
    @GeneratedValue
    private int orgid;
    private String orgName;

    @OneToMany(mappedBy = "organization")
    private List<User> users;

    public Organization(int id, String orgName) {
        this.orgid = id;
        this.orgName = orgName;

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
}
