package coms309;

import org.springframework.web.bind.annotation.*;

@RestController
class WelcomeController {

    @GetMapping("/")
    public String welcome() {
        return "LOCAL PORT 8080 IS VERY COOL. \n Add \"/CRUD\"  to the end of the URL and mess around with the " +
                "different request methods to experience my changes!";
    }

    @RequestMapping(method = RequestMethod.POST,path = "/CRUD")
    public String post(){
        return "This is what shows when you use a POST request method!";
    }

    @RequestMapping(method = RequestMethod.GET,path = "/CRUD")
    public String get(){
        return "This is what shows when you use a GET request method!";
    }

    @RequestMapping(method = RequestMethod.PUT,path = "/CRUD")
    public String put(){
        return "This is what shows when you use a PUT request method!";
    }

    @RequestMapping(method = RequestMethod.DELETE,path = "/CRUD")
    public String delete(){
        return "This is what shows when you use a DELETE request method!";
    }

    @GetMapping("/{name}")
    public String welcome(@PathVariable String name) {
        return "Hello " + name + " Goodluck in coms 309!    :)";
    }
}
