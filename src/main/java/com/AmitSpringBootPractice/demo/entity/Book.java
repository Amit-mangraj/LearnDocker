package com.AmitSpringBootPractice.demo.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import static jakarta.persistence.GenerationType.SEQUENCE;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy=SEQUENCE, generator="CUST_SEQ")
    private int id;

    @NotBlank(message = "book name cannot be empty")
    @Size(min = 2,max = 20,message = "book name should be atleast 2 characters")
    private String book_Name;

    @NotBlank(message = "author name cannot be emppty")
    @Size(min = 2,max = 20,message = "book name should be atleast 2 characters")
    private String author;

    @Min(value = 20, message = "price cannot be less than 20")
    @Max(value = 200,message = "Price cannot be more than 200")
    private int price;


    public Book(int id, String book_Name, String author, int price) {
        this.id = id;
        this.book_Name = book_Name;
        this.author = author;
        this.price = price;
    }

    public int getId() {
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

    public void setId(int id) {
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
