package com.classwork.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.Clock;

@Controller
public class LoginController {
//    private final Clock systemClock;

//    public LoginController(Clock systemClock) {
//        this.systemClock = systemClock;
//    }

    @GetMapping("/login")
    public String login(){
        return "login";

    }

    @PostMapping("/checkPassword")
    public String checkPassword(
            @RequestParam("password") String password){

        System.out.println("Password entered: [" + password + "]");
        if(password.trim().equals("1234")){
            System.out.println("success");
            return "redirect:/index";
        }
        else{

            return "login";

        }

    }

}