package coms309;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

/**
 * Simple Hello World Controller to display the string returned
 *
 * @author Vivek Bengre
 */

@RestController
class WelcomeController {
    ArrayList<String> list = new ArrayList<String>();

    @RequestMapping()

    @GetMapping("/")
    public String welcome() {
        return "Hello!! This is the 2nd tutorial from the UNIT 1 SPRINGBOOT tutorials :)";
    }


}
