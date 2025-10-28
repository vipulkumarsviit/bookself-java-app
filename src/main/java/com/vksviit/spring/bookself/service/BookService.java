package com.vksviit.spring.bookself.service;

import com.vksviit.spring.bookself.model.Book;
import com.vksviit.spring.bookself.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(String id) {
        return bookRepository.findById(id);
    }

    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    public Optional<Book> updateBook(String id, Book bookDetails) {
        Optional<Book> optionalBook = bookRepository.findById(id);
        if (optionalBook.isPresent()) {
            Book existingBook = optionalBook.get();
            existingBook.setTitle(bookDetails.getTitle());
            existingBook.setAuthor(bookDetails.getAuthor());
            existingBook.setIsbn(bookDetails.getIsbn());
            existingBook.setPublicationYear(bookDetails.getPublicationYear());
            existingBook.setGenre(bookDetails.getGenre());
            existingBook.setAvailable(bookDetails.isAvailable());
            return Optional.of(bookRepository.save(existingBook));
        } else {
            return Optional.empty(); // Indicate that the book was not found
        }
    }

    public void deleteBook(String id) {
        // You might want to check if the book exists before deleting
        // if (!bookRepository.existsById(id)) {
        //     throw new ResourceNotFoundException("Book not found with id: " + id);
        // }
        bookRepository.deleteById(id);
    }

    public List<Book> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }

    public List<Book> getBooksByGenre(String genre) {
        return bookRepository.findByGenre(genre);
    }

    public List<Book> searchBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }
}
