package com.examly.springapp.service;

import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepo repo;

    public Book saveBook(Book book) {
        return repo.save(book);
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public Book getBookById(Long id) {
        Optional<Book> temp = repo.findById(id);
        if(temp.isPresent()){
            Book t = temp.get();
            return t;
        }
        return null;
    }

    public Book updateBook(Long id, Book book) {
        if (repo.existsById(id)) {
            book.setId(id);
            return repo.save(book);
        }
        return null;
    }

    public List<Book> getBooksByCategory(String categoryName) {
        return repo.findByBookCategory_CategoryName(categoryName);
    }

    public Book getBookByTitle(String title) {
        Book temp = repo.findByTitle(title);
        return temp;
    }
}