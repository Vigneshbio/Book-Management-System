package com.example.Library.MAnagement.System.service;

import com.example.Library.MAnagement.System.entity.Login;
import com.example.Library.MAnagement.System.reposirty.LoginRepositry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoginService {

    @Autowired
    private LoginRepositry repositry;

    public List<Login> finlogin(){
        return repositry.findAll();
    }
    public Login savelogin(Login login)
    {
        return repositry.save(login);
    }
    public Optional<Login> searchbyemail(String email)
    {
        return repositry.findByEmail(email);
    }
    public Optional<Login> searchbypassword(String password)
    {
        return repositry.findByPassword(password);
    }
}
