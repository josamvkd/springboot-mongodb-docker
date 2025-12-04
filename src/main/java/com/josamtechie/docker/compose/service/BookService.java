package com.josamtechie.docker.compose.service;

import com.josamtechie.docker.compose.dao.BookRepository;
import com.josamtechie.docker.compose.model.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService
{
    private BookRepository repository;

    public BookService(BookRepository repository)
    {
        this.repository = repository;
    }


    public Book saveBook(Book book){
        return repository.save(book);
    }

    public List<Book> getBooks(){
        return repository.findAll();
    }

}
