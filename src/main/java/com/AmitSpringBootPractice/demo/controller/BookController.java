package com.AmitSpringBootPractice.demo.controller;

import com.AmitSpringBootPractice.demo.entity.Book;
import com.AmitSpringBootPractice.demo.service.BookSerive;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {
    @Autowired
    BookSerive bookSerive;

    @GetMapping("/getBook")
    public List<Book> findAllBooks(){
        return bookSerive.getBookList();
    }
    @GetMapping("/{id}")
    public Book findBookWithId(@PathVariable int id){
        return  bookSerive.getBookById(id);
    }


    @PostMapping("/addBook")
    public ResponseEntity<List<Book>> addBook(@Valid @RequestBody Book book){
        List<Book> bookList = bookSerive.getBookList();
        int bookId = bookList.stream().mapToInt(Book::getId).max().orElse(0)+1;
        book.setId(bookId);
        List<Book> saveBook = bookSerive.addBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveBook);
    }

    @PutMapping("/updateBook/{id}")
    public Book updateBook(@PathVariable int id, @RequestBody Book book){
        return bookSerive.updateBookBId(id,book);
    }

    @DeleteMapping("/deleteBook/{id}")
    public List<Book> deleteBook(@PathVariable int id){
        return  bookSerive.deleteBookById(id);
    }
}
