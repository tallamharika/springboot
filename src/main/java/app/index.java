package app;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class index {

    @GetMapping("/")
    String m1() {
        return "hello";
    }

    @GetMapping("/register")
    String m2() {
        return "register";
    }
    @GetMapping("/login")
    String m3() {
        return "login";
    }
    @PostMapping("/register")
    String m3(@RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            Model model) {
        model.addAttribute("name", name);
        model.addAttribute("email", email);
        model.addAttribute("password", password);

        return "Admin";
    }
}