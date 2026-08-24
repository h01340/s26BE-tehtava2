package week2.harjoitukset.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloController {

    /**
     * handle GET request to the path /hello with two parameters
     * called name and age.
     */
    @GetMapping("/hello")
    public String sayHello(@RequestParam String name,
            @RequestParam String age, Model model) {
        model.addAttribute("nimi", name);
        model.addAttribute("ika", age);
        return "hello";
    }

}
