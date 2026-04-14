package com.AmitSpringBootPractice.demo.serviceImpl;

import com.AmitSpringBootPractice.demo.entity.Book;
import com.AmitSpringBootPractice.demo.repo.BookRepository;
import com.AmitSpringBootPractice.demo.service.BookSerive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookSerive {
    @Autowired
    BookRepository bookrepository;

    @Override
    public List<Book> getBookList() {
        return bookrepository.getBooklist();
    }

    @Override
    public Book getBookById(int id) {
        return bookrepository.getBookByid(id);
    }

    @Override
    public Book updateBookBId(int id, Book book) {
        return bookrepository.updateById(id,book);
    }

    @Override
    public List<Book> addBook(Book book) {
        List<Book> bookList = bookrepository.getBooklist();
        bookList.add(book);
        return bookList;
    }

    @Override
    public List<Book> deleteBookById(int id) {
       return bookrepository.deleteBookById(id);
    }
}
