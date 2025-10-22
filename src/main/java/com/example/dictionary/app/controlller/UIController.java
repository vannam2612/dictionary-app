package com.example.dictionary.app.controlller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class UIController {

    @GetMapping("/home")
    public RedirectView home() {
        return new RedirectView("/home.html");
    }
}
