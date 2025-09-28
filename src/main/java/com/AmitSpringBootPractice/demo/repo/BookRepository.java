package com.AmitSpringBootPractice.demo.repo;
import com.AmitSpringBootPractice.demo.entity.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {
   private final List<Book> bookList= new ArrayList<>();

    public BookRepository() {
        bookList.add(new Book(1,"Time","Amit",121));
        bookList.add(new Book(2,"Space","Anmol",235));
        bookList.add(new Book(3,"Reality","Kaustav",543));
        bookList.add(new Book(4,"Physics","Unknown",153));
    }

    public List<Book> getBooklist() {
        return bookList;
    }

    public Book getBookByid(int id) {
        return bookList.stream().filter(b -> b.getId()==id).findFirst().orElse(null);
    }

    public Book updateById(int id, Book book) {
        Book existingBook = bookList.stream().filter(b->b.getId()==id).findFirst().orElse(null);
        if(existingBook!=null){
            if(book.getBook_Name()!=null){
                existingBook.setBook_Name(book.getBook_Name());
            } else if (book.getAuthor()!=null) {
                existingBook.setAuthor(book.getAuthor());
            } else if (book.getPrice()!=existingBook.getPrice()) {
                existingBook.setPrice(book.getPrice());
            }
        }
        return existingBook;
    }

    public List<Book> deleteBookById(int id) {
        bookList.removeIf(b->b.getId()==id);
        for (int i = 0; i < bookList.size(); i++) {
            bookList.get(i).setId(i+1);
        }
        return bookList;
    }
}
