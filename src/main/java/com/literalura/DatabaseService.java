package com.literalura;

import java.sql.*;

public class DatabaseService {
    private Connection conn;

    public void init() {
        try {
            conn = DriverManager.getConnection("jdbc:h2:mem:literalura;DB_CLOSE_DELAY=-1");
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS books (title VARCHAR, author VARCHAR, lang VARCHAR)");
        } catch (Exception e) {
            System.out.println("DB error: " + e.getMessage());
        }
    }

    public void saveBook(Book book) {
        try {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO books VALUES (?, ?, ?)");
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor().getName());
            ps.setString(3, book.getLanguage());
            ps.execute();
        } catch (Exception e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    public void listBooks() {
        try {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM books");
            while (rs.next()) {
                System.out.println(rs.getString("title") + " - " + rs.getString("author") + " (" + rs.getString("lang") + ")");
            }
        } catch (Exception e) {
            System.out.println("List error: " + e.getMessage());
        }
    }

    public void listAuthors() {
        try {
            ResultSet rs = conn.createStatement().executeQuery("SELECT DISTINCT author FROM books");
            while (rs.next()) {
                System.out.println(rs.getString("author"));
            }
        } catch (Exception e) {
            System.out.println("List error: " + e.getMessage());
        }
    }

    public void listBooksByLanguage(String lang) {
        try {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM books WHERE lang = ?");
            ps.setString(1, lang);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getString("title") + " - " + rs.getString("author"));
            }
        } catch (Exception e) {
            System.out.println("List error: " + e.getMessage());
        }
    }
}
