package com.AmitSpringBootPractice.demo.service;

import com.AmitSpringBootPractice.demo.entity.Book;
import com.AmitSpringBootPractice.demo.serviceImpl.BookServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public interface BookSerive {
    List<Book> getBookList();
    Book getBookById(int id);
    Book updateBookBId(int id,Book book);
    List<Book> addBook(Book book);
    List<Book> deleteBookById(int id);
}
