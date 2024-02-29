package coms309.TriviaBum.PlayerConnect;


import coms309.TriviaBum.Users.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import coms309.TriviaBum.Organization.Organization;

import java.util.List;
import java.util.Optional;


@RestController
public class PlayerConnectController {

    @Autowired
    PlayerConnectRepository playerConnectRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "playerconnect")
    List<PlayerConnect> getAllPlayerConnects(){
        return playerConnectRepository.findAll();
    }

    @PostMapping(path = "playerconnect/{username}/{orgId}")
    PlayerConnect PostPlayerConnectByPath(@PathVariable User username, @PathVariable Organization orgId){
        PlayerConnect newPlayerConnect = new PlayerConnect(1, username, orgId);
        return playerConnectRepository.save(newPlayerConnect);
    }

    @GetMapping(path = "playerconnect/{username}")
    PlayerConnect GetPlayerConnectByPath(@PathVariable String username){
        List<PlayerConnect> playerConnectList = playerConnectRepository.findAll();
        for(int i = 0; i < playerConnectList.size(); i++){
            if(playerConnectList.get(i).getPlayerConnect().equals(username)){
                return playerConnectList.get(i);
            }
        }
        return null;
    }

    @PutMapping("playerconnect/{id}")
    Optional<PlayerConnect> updatePlayerConnect(@PathVariable Long id, @RequestBody PlayerConnect request){
        if(playerConnectRepository.findById(id) == null){
            return null;
        }
        playerConnectRepository.save(request);
        return playerConnectRepository.findById(id);
    }

    @DeleteMapping(path = "playerconnect/{id}")
    String deletePlayerConnect(@PathVariable Long id){
        playerConnectRepository.deleteById(id);
        return success;
    }


}
