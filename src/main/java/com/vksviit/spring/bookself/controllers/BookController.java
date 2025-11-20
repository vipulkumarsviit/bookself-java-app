package com.vksviit.spring.bookself.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vksviit.spring.bookself.exception.ResourceNotFoundException;
import com.vksviit.spring.bookself.model.Book;
import com.vksviit.spring.bookself.response.ApiResponse;
import com.vksviit.spring.bookself.service.BookService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Book>>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return new ResponseEntity<>(ApiResponse.success(books, HttpStatus.OK), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> getBookById(@PathVariable String id) {
        Book book = bookService.getBookById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        return new ResponseEntity<>(ApiResponse.success(book, HttpStatus.OK), HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<Book>> createBook(@Valid @RequestBody Book book) { // Add @Valid for validation
        Book createdBook = bookService.createBook(book);
        return new ResponseEntity<>(ApiResponse.success(createdBook, "Book created successfully", HttpStatus.CREATED), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<Book>> updateBook(@PathVariable String id, @Valid @RequestBody Book bookDetails) { // Add @Valid
        Book updatedBook = bookService.updateBook(id, bookDetails)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        return new ResponseEntity<>(ApiResponse.success(updatedBook, "Book updated successfully", HttpStatus.OK), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable String id) {
        bookService.deleteBook(id);
        return new ResponseEntity<>(ApiResponse.success(null, "Book deleted successfully", HttpStatus.NO_CONTENT), HttpStatus.NO_CONTENT);
    }

    @GetMapping("/author/{author}")
    public ResponseEntity<ApiResponse<List<Book>>> getBooksByAuthor(@PathVariable String author) {
        List<Book> books = bookService.getBooksByAuthor(author);
        return new ResponseEntity<>(ApiResponse.success(books, HttpStatus.OK), HttpStatus.OK);
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<ApiResponse<List<Book>>> getBooksByGenre(@PathVariable String genre) {
        List<Book> books = bookService.getBooksByGenre(genre);
        return new ResponseEntity<>(ApiResponse.success(books, HttpStatus.OK), HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Book>>> searchBooks(@RequestParam String title) {
        List<Book> books = bookService.searchBooksByTitle(title);
        return new ResponseEntity<>(ApiResponse.success(books, HttpStatus.OK), HttpStatus.OK);
    }
}