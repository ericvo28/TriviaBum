package coms309.TriviaBum.Organization;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Organization {


    @Id
    @GeneratedValue
    private int orgid;
    private String orgName;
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
