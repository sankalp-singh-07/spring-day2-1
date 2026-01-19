package com.example.revision2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class revision_2 {
    @GetMapping("/")
    public String home(){
        return "This is first home page";
    }
    @GetMapping("/profile")
    public String profile(){
        return "This is first profile page";
    }
    @GetMapping("/about")
    public String about(){
        return "This is first about page";
    }
}
