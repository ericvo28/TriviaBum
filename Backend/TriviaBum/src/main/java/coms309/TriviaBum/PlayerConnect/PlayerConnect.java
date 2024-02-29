package coms309.TriviaBum.PlayerConnect;

import jakarta.persistence.*;
import coms309.TriviaBum.Users.User;
import coms309.TriviaBum.Users.UserRepository;
import coms309.TriviaBum.Organization.Organization;
import coms309.TriviaBum.Organization.OrganizationRepository;



/**
 *
 * @author Eric Vo, Ethan Gruening
 * 
 */ 

@Entity
//@Table(name = "user")
public class PlayerConnect {

     /* 
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int playerId;
    private String playerUsername;

    @ManyToOne
    @JoinColumn(name = "user")
    private User user;

    @ManyToOne
    @JoinColumn(name = "organization")
    private Organization orgId;



    public PlayerConnect(int id, User username, Organization orgId) {
        this.playerId = id;
        this.user = username;
        this.orgId = orgId;
    }

    public PlayerConnect() {
    }

    // =============================== Getters and Setters for each field ================================== //

    public int getPlayerId(){
        return playerId;
    }

    public void setPlayerId(int id){
        this.playerId = id;
    }

    public String getPlayerConnect(){
        return this.playerUsername;
    }
    public void setPlayerConnect(String name){
        this.playerUsername = name;
    }


    
}
