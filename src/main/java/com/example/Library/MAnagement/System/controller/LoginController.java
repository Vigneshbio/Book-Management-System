package com.example.Library.MAnagement.System.controller;

import com.example.Library.MAnagement.System.entity.Login;
import com.example.Library.MAnagement.System.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/login")
public class LoginController {
    @Autowired
    private LoginService services;

    public LoginController (LoginService services)
    {
        this.services=services;
    }

    @GetMapping("/Getlogin")
    public List<Login> getlogin()
    {
        return services.finlogin();
    }
    @PostMapping("/Insert")
    public Login insertlogin(@RequestBody Login login){
        return services.savelogin(login);
    }

    @GetMapping("/findby/{email}/{password}")
    public boolean verifylogin(@PathVariable String email,@PathVariable String password)
    {
        return services.searchbyemail(email).map(usr->
            usr.getPassword().equals(password)).orElse(false);
    }

}
