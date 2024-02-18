package coms309;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

/**
 * Simple Hello World Controller to display the string returned
 *
 * @author Vivek Bengre
 */

@RestController
class WelcomeController {
    ArrayList<String> list = new ArrayList<String>();
    boolean initialize = false;

    @RequestMapping(method = RequestMethod.POST, path = "/list")
    public String initializeList(){
        if(initialize){
            return "Dummy you can't initialize something that is already initialized";
        }
        else{
            initialize = true;
            return "An ArrayList has been initialized";
        }
    }


    @RequestMapping(method = RequestMethod.GET, path = "/list")
    public String getList(){
        if (initialize) {
            String listString = String.join(", ", list);
            return ("The following items are in the list: \n" +
                    listString);
        }
        else {
            return "cannot show values of a list that has not been initialized yet.... dummy";
        }
    }


    @RequestMapping(method = RequestMethod.PUT, path = "/list/{value}")
    public String updateList(@PathVariable("value") String value){
        if (initialize) {
            list.add(value);
            return (value + " has been added to the list");
        }
        else{
            return "cannot add stuff a list that has not been initalized yet...";
        }
    }

    @RequestMapping(method = RequestMethod.DELETE, path = "/list")
    public String deleteList(){
        if (initialize) {
            list.clear();
            initialize = false;
            return "The list has been deleted, and the list has been de-initialized \n(technically not true...)";
        }
        else{
            return "can't delete something that has not been initialized yet... dummy";
        }
    }

    @RequestMapping(method = RequestMethod.DELETE, path = "/list/{value}")
    public String deleteSpecificString(@PathVariable("value") String value){
        if (initialize){
            list.remove(value);
            return (value + " has been removed from the list");
        }
        else{
            return "cannot delete something from a list that has not been initalized yet... dummy :)";
        }
    }



    @GetMapping("/")
    public String welcome() {
        return "Hello!! This is the 2nd tutorial from the UNIT 1 SPRINGBOOT tutorials :) \n" +
                "Try adding /list and messing around with CRUD features :)";
    }


}
