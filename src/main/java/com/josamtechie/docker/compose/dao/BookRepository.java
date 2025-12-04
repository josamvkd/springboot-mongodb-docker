package com.josamtechie.docker.compose.dao;

import com.josamtechie.docker.compose.model.Book;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BookRepository extends MongoRepository<Book, Integer>
{
}
