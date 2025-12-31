package com.example.Library.MAnagement.System.reposirty;

import com.example.Library.MAnagement.System.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookRepositry extends JpaRepository<Book,Integer> {

    Optional<Book> findByName(String name);
}
