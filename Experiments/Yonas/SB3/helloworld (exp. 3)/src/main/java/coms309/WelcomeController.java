package coms309;

import org.springframework.web.bind.annotation.*;

@RestController
class WelcomeController {

    int i = 0;
    boolean initialized = false;

    @GetMapping("/")
    public String welcome() {
        return "Hello, add /counter to the url and mess around with the CRUD features :)";
    }

    //initialize a "counter"
    @RequestMapping(method =  RequestMethod.POST, path = "/counter")
    public String initializeCounter(){
        if(!initialized) {
            int i = 0;
            initialized = true;
            return "Integer i has been initialized with a default value of 0";
        }
        else {
            return "Integer i has already been initialized, no reason to initialize again!";
        }
    }

    //returns the current value of the "counter"
    @RequestMapping(method = RequestMethod.GET, path = "/counter")
    public String getCounter(){
        if(initialized){
            i += 1;
            return ("Currently the integer i has a value of " + (i - 1) + "\n" +"Now adding 1 to the value of i...");
        }
        else{
            return ("Integer i has not been initialized yet");
        }
    }

    //updates the value of the "counter" from input
    @RequestMapping(method =  RequestMethod.PUT, path = "/counter/{number}")
    public String updateCounter(@PathVariable("number") int number){
        if(initialized){
            i = number;
            return ("Integer i has been updated to the value of " + i);
        }
        else{
            return ("Integer i has not been initialized yet, cannot update value" );
        }
    }

    //"Delete" (not really) the counter
    @RequestMapping(method = RequestMethod.DELETE, path = "/counter")
    public String deleteCounter(){
        if(initialized){
            int i = 0;
            initialized = false;
            return ("Integer i has been deleted and de-initialized");
        }
        else{
            return ("Integer i has not been initialized. You dummy, you can't delete something that doesn't exist.");
        }
    }


    @GetMapping("/{name}")
    public String welcome(@PathVariable String name) {
        return "Hello " + name + ", add /counter to the url and mess around with the CRUD features :)";
    }
}
