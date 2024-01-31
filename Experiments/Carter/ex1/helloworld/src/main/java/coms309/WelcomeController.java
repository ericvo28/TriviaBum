package coms309;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
class WelcomeController {

    @GetMapping("/")
    public void welcome() {
        return;
    }

    @GetMapping("/{name}")
    public String welcome(@PathVariable String name) {
        if(name.equals("Carter Bebee"))
            return "Hello, This is the First Experiment, I just edited a tutorial to make sure it worked! My name is " + name;
        else{
            return "Please Re-enter the name!, I'm not " + name;
        }
    }
}
