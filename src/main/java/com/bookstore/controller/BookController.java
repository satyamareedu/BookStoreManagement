package com.bookstore.controller;

import com.bookstore.entity.Book;
import com.bookstore.entity.MyBooklist;
import com.bookstore.service.BookService;
import com.bookstore.service.MyBookListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService service;

    @Autowired
    private MyBookListService myBookListService;
    @GetMapping("/")
    public String Home()
    {
        return  "home";
    }
    @GetMapping("/book_register")
    public String bookRegister()
    {
        return "bookRegister";
    }
    @GetMapping("/available_books")
    public ModelAndView getAllBooks()
    {
        List<Book> list=service.getAllBooks();
        ModelAndView m=new ModelAndView();
        //m.setViewName("booklist");
        return new ModelAndView("bookslist","book",list);
    }
    @PostMapping("/save")
    public  String addBook(@ModelAttribute Book b)
    {
        service.save(b);
        return "redirect:/available_books";

    }

    @GetMapping("/my_books")
    public String getMyBooks(Model model)
    {
        List<MyBooklist> list=myBookListService.getAllMyBooks();
        model.addAttribute("book",list);
        return "MyBooks";
    }

//    @RequestMapping("/mylist/{id}")
//    public String getMyList(@PathVariable("id") int id)
//    {
//        Book b=service.getBookById(id);
//        MyBooklist mb=new MyBooklist(b.getId(), b.getName(),b.getAuthor(),b.getPrice());
//        myBookListService.saveMyBooks(mb);
//        return "redirect:/my_books";
//    }

    @RequestMapping("/mylist/{id}")
    public String getMyList(@PathVariable("id") int id) {
        Book b = service.getBookById(id);

        MyBooklist mb = new MyBooklist();
        mb.setName(b.getName());
        mb.setAuthor(b.getAuthor());
        mb.setPrice(b.getPrice());

        // ❌ DO NOT SET ID
        // mb.setId(b.getId());

        myBookListService.saveMyBooks(mb);

        return "redirect:/my_books";
    }

    @RequestMapping("/editBook/{id}")
    public String editBook(@PathVariable("id") int id, Model model)
    {
      Book b=  service.getBookById(id);
      model.addAttribute("book",b);
        return "BookEdit";
    }
    @RequestMapping("/deleteBook/{id}")

    public String deleteBook(@PathVariable("id") int id)
    {
        service.deleteById(id);
        return "redirect:/available_books";
    }

}
