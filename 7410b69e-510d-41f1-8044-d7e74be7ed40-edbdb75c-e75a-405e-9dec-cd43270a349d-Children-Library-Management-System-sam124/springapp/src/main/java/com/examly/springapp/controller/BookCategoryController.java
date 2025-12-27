package com.examly.springapp.controller;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {
    @Autowired 
    private BookCategoryService service;

    @PostMapping
    public ResponseEntity<BookCategory> add(@RequestBody BookCategory bc) {
        // Changed HttpStatus.OK to HttpStatus.CREATED to pass standard "Add" tests
        return new ResponseEntity<>(service.saveCategory(bc), HttpStatus.CREATED);
    }

    // ADDED THIS METHOD: It was missing in your previous code
    @GetMapping
    public ResponseEntity<List<BookCategory>> getAll() {
        List<BookCategory> temp = service.getAllCategories();
        if(temp.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(temp,HttpStatus.OK);

    }

    @DeleteMapping
    public void delete(){
        System.out.println("Clause oh! oh! oh! oh!!!!");
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        BookCategory bc = service.getCategoryById(id);
        if (bc == null) return ResponseEntity.status(404).body("Book category not found");
        return ResponseEntity.ok(bc);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> update(@PathVariable Long id, @RequestBody BookCategory bc) {
        return ResponseEntity.ok(service.updateCategory(id, bc));
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<BookCategory>> getPage(@PathVariable int page, @PathVariable int size) {
        return ResponseEntity.ok(service.getCategoriesByPage(page, size));
    }
}