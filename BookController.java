package com.example.bms.controller;

import com.example.bms.entity.Book;
import com.example.bms.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return service.addBook(book);
    }
    @PostMapping("/bulk")
    public List<Book> addBooks(@RequestBody List<Book> books) {
        return service.addBooks(books);

    }

    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        return service.updateBook(id, book);
    }
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return service.getBookById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        service.deleteBook(id);
    }
    @DeleteMapping("/bulk")
    public void deleteMultipleBooks(@RequestBody List<Long> ids) {
        service.deleteMultipleBooks(ids);
    }
}