package com.bookstore.btth.controller;

import com.bookstore.btth.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    
    private List<Book> books;
    
    public BookController() {
        this.books = new ArrayList<>();
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        books.add(new Book(1, "Lập Trình Java", "Nguyễn Văn A", 250000));
        books.add(new Book(2, "Lập Trình react", "Nguyễn Văn B", 350000));
        books.add(new Book(3, "Lập Trình Python", "Nguyễn Văn C", 400000));
        books.add(new Book(4, "Lập Trình C", "GNguyễn Văn D", 320000));
    }
    
    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("title", "Danh Sách Sách");
        model.addAttribute("books", books);
        return "list";
    }
    
    @GetMapping("/{id}")
    public String detailBook(@PathVariable int id, Model model) {
        Book book = books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
        
        if (book != null) {
            model.addAttribute("title", "Chi Tiết Sách");
            model.addAttribute("book", book);
            return "detail";
        }
        
        return "redirect:/books";
    }
}
