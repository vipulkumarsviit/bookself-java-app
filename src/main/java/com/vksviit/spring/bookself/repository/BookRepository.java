package com.vksviit.spring.bookself.repository;

import com.vksviit.spring.bookself.model.Book;
import org.springframework.data.mongodb.repository.MongoRepository;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface BookRepository extends MongoRepository<Book, String> {
    // Spring Data automatically provides CRUD operations (save, findById, findAll, deleteById)

    // You can add custom query methods if needed
    List<Book> findByAuthor(String author);
    List<Book> findByGenre(String genre);
    List<Book> findByTitleContainingIgnoreCase(String title); // Case-insensitive search
}