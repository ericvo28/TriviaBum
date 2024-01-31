package coms309;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
class WelcomeController {

    @GetMapping("/{title}")
    public String title(@PathVariable String title) {

        if(title.equals("Trivia Bum")) {

            System.out.println();
            System.out.println();
            System.out.println();

            String[] asciiArt = {
                    "  .-----..---. .-..-..-..-. .--.   .---. .-..-..-..-. ",
                    "  `-. .-': .; :: :: :: :: :: .; :  : .; :: :: :: `' : ",
                    "    : :  :   .': :: :: :: ::    :  :   .': :: :: .. : ",
                    "    : :  : :.`.: :: `' ;: :: :: :  : .; :: :; :: :; : ",
                    "    :_;  :_;:_;:_; `.,' :_;:_;:_;  :___.'`.__.':_;:_; ",
            };

            for (String line : asciiArt) {
                System.out.println(line);
            }

            System.out.println("Hello, welcome to a cool title for a cool game!");

            return "Please check the console in Intellij, Thank you for checking out our Title!";
        }
        else {
            return "Please Re-enter the title of the project!, It's not " + title;
        }
    }
}
