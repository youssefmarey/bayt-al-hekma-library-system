package org.example.model;

public class Book extends LibraryItem {
    private String author;
    public Book(int id, String title, String author) {
        super(id , title , "Book" , 0.50);
        setAuthor(author);
    }

    private void setAuthor(String author) {
        if (author == null || author.isBlank()){
            throw new IllegalArgumentException("Author is empty");
        }
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }
}
