package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows") 
public class BorrowController {
    public void Pack(@PathVariable String kk){
        System.err.println(".");
    }
}