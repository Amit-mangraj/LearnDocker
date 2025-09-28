package com.AmitSpringBootPractice.demo.controller;

import com.AmitSpringBootPractice.demo.entity.Book;
import com.AmitSpringBootPractice.demo.service.BookSerive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {
    @Autowired
    BookSerive bookSerive;

    @GetMapping
    public List<Book> findAllBooks(){
        return bookSerive.getBookList();
    }
    @GetMapping("/{id}")
    public Book findBookWithId(@PathVariable int id){
        return  bookSerive.getBookById(id);
    }
    @PostMapping
    public List<Book> addBook(@RequestBody Book book){
        List<Book>bookList= bookSerive.getBookList();
        int newId = bookList.size() + 1;
        book.setId(newId);
        bookList.add(book);
        return bookList;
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
