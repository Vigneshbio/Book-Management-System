package com.example.Library.MAnagement.System.reposirty;

import com.example.Library.MAnagement.System.entity.Login;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LoginRepositry extends JpaRepository<Login,Integer> {
    Optional<Login> findByEmail(String email);
    Optional<Login> findByPassword(String password);

}
