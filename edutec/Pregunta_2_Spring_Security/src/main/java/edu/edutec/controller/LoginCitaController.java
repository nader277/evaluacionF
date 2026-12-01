package edu.edutec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginCitaController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping({"/", "/citas"})
    public String moduloCitas() {
        return "citas";
    }
}
