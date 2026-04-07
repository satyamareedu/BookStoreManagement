package com.bookstore.service;

import com.bookstore.entity.MyBooklist;
import com.bookstore.repository.MyBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyBookListService {
    @Autowired
    private MyBookRepository myBookRepository;
    public void saveMyBooks(MyBooklist book)
    {
        myBookRepository.save(book);
    }

    public List<MyBooklist> getAllMyBooks()
    {
        return myBookRepository.findAll();
    }

    public void deleteById(int id)
    {
        myBookRepository.deleteById(id);
    }
}
