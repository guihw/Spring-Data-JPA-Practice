package com.guilh.simpleApi.controller;

import com.guilh.simpleApi.dtos.BookRecordDto;
import com.guilh.simpleApi.model.BookModel;
import com.guilh.simpleApi.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookstore")
public class apiController {

    private final BookService bookService;

    public apiController(BookService bookService){
        this.bookService = bookService;
    }

    @GetMapping("/")
    public String hello(){
        return "Hello World!";
    }

    @PostMapping
    public ResponseEntity<BookModel> saveBook(@RequestBody BookRecordDto bookRecordDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.saveBook(bookRecordDto));
    }
}
