package com.josamtechie.docker.compose.controller;

import com.josamtechie.docker.compose.model.Book;
import com.josamtechie.docker.compose.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController
{
    private BookService service;

    public BookController(BookService service)
    {
        this.service = service;
    }

    @PostMapping
    public Book saveBook(@RequestBody Book book)
    {
        return service.saveBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks()
    {
        return service.getBooks();
    }
}
