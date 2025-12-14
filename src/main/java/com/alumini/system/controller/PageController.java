package com.alumini.system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "index"; // index.html in templates folder
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register"; // register.html
    }

    @GetMapping("/view")
    public String viewPage() {
        return "find"; // view.html
    }

    @GetMapping("/about")
    public String aboutPage() {
        return "about"; // about.html
    }
    
   
}
