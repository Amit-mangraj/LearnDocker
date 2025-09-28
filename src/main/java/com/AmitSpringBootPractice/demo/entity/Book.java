package com.AmitSpringBootPractice.demo.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Book {
    @Id
    @GeneratedValue
    private Integer id;
    private String book_Name;
    private String author;
   private int price;

    public Book(Integer id, String book_Name, String author, int price) {
        this.id = id;
        this.book_Name = book_Name;
        this.author = author;
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public String getBook_Name() {
        return book_Name;
    }

    public String getAuthor() {
        return author;
    }

    public int getPrice() {
        return price;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setBook_Name(String book_Name) {
        this.book_Name = book_Name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", book_Name='" + book_Name + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                '}';
    }
}
