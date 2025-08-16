package com.literalura;

public class Book {
    private String title;
    private Author author;
    private String language;

    public Book(String title, Author author, String language) {
        this.title = title;
        this.author = author;
        this.language = language;
    }

    public String getTitle() { return title; }
    public Author getAuthor() { return author; }
    public String getLanguage() { return language; }

    @Override
    public String toString() {
        return title + " - " + author.getName() + " (" + language + ")";
    }
}
