package com.example.Library.MAnagement.System.controller;

import com.example.Library.MAnagement.System.entity.Book;
import com.example.Library.MAnagement.System.service.BookServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/Library")
public class BookController {

    @Autowired
    private BookServices services;

    public BookController(BookServices service)
    {
        this.services=service;
    }
    @GetMapping("/getallbook")
    public List<Book>BookList(){
        return services.BookList();
    }

    @PostMapping("/insertbook")
    public Book insertbook(@RequestBody Book book){
        return services.savebook(book);
    }

    @DeleteMapping("/deletebook/{id}")
    public ResponseEntity<Book>deletebook(@PathVariable int id){
        services.deletebook(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getbyid/{id}")
    public ResponseEntity<Book> getbyid(@PathVariable int id)
    {
        return services.searchbyid(id).map(ResponseEntity::ok).orElse(ResponseEntity.noContent().build());
    }

    @GetMapping("/getbyname/{name}")
    public ResponseEntity<Book> getbyname(@PathVariable String name)
    {
        return services.searchbyname(name).map(ResponseEntity::ok).orElse(ResponseEntity.noContent().build());
    }

    @PutMapping("/updatebyid/{id}")
    public ResponseEntity<Book> updateemployee(@PathVariable int id,@RequestBody Book book)
    {
        return services.searchbyid(id).map(bk->{
            bk.setAuthor(book.getAuthor());
            bk.setName(book.getName());
            bk.setGenre(book.getGenre());
            bk.setCost(book.getCost());
            bk.setStock(book.getStock());
            return ResponseEntity.ok(services.savebook(bk));
        }).orElse(ResponseEntity.noContent().build());
    }



}
