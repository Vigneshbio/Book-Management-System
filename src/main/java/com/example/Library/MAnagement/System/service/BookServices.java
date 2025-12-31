package com.example.Library.MAnagement.System.service;

import com.example.Library.MAnagement.System.entity.Book;
import com.example.Library.MAnagement.System.reposirty.BookRepositry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServices {

    @Autowired
    private BookRepositry repositry;
    public List<Book> BookList()
    {
        return repositry.findAll();
    }

    public Book savebook(Book book)
    {
        return repositry.save(book);
    }
    public Optional<Book> searchbyid(int id)
    {
        return repositry.findById(id);
    }
    public Optional<Book> searchbyname(String name)
    {
        return repositry.findByName(name);
    }
    public void deletebook(int id)
    {
        repositry.deleteById(id);
    }

}
