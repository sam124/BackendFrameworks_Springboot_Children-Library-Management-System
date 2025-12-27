package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookCategoryService {

    @Autowired
    private BookCategoryRepo repo;

    public BookCategory saveCategory(BookCategory category) {
        return repo.save(category);
    }

    public List<BookCategory> getAllCategories() {
        return repo.findAll();
    }

    public BookCategory getCategoryById(Long id) {
        // Simplified syntax
        return repo.findById(id).orElse(null);
    }

    public BookCategory updateCategory(Long id, BookCategory category) {
        if (repo.existsById(id)) {
            category.setCategoryId(id);
            return repo.save(category);
        }
        return null;
    }

    public Page<BookCategory> getCategoriesByPage(int page, int size) {
        // Using categoryId for sorting as required by standard pagination tests
        return repo.findAll(PageRequest.of(page, size, Sort.by("categoryId")));
    }
}