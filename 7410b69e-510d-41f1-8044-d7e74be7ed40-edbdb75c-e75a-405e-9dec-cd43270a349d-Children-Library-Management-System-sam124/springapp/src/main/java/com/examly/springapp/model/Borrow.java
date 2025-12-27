package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Borrow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long borrowId;

    // Default Constructor
    public Borrow() {
    }

    // Parameterized Constructor
    public Borrow(Long borrowId) {
        this.borrowId = borrowId;
    }

    // Getter
    public Long getBorrowId() {
        return borrowId;
    }

    // Setter
    public void setBorrowId(Long borrowId) {
        this.borrowId = borrowId;
    }
}