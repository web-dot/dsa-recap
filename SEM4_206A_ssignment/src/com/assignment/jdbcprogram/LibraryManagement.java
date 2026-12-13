package com.assignment.jdbcprogram;

import java.sql.*;
import java.util.Scanner;

public class LibraryManagement {

	
	  static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=library";
	    static final String USER = "sa";
	    static final String PASSWORD = "123";
	    
	    
	    public static void issueBook(int bookId) {
	        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
	        	System.out.println("connection successful");
	            String query = "UPDATE books SET issued = 1 WHERE book_id = ? AND issued = 0";
	            PreparedStatement ps = con.prepareStatement(query);
	            ps.setInt(1, bookId);

	            int rows = ps.executeUpdate();

	            if (rows > 0) {
	                System.out.println("Book issued successfully.");
	            } else {
	                System.out.println("Book not available or already issued.");
	            }

	        } catch (SQLException e) {
	            System.out.println("Error issuing book: " + e.getMessage());
	        }
	    }

	    // Method to return a book
	    public static void returnBook(int bookId) {
	        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

	            String query = "UPDATE books SET issued = false WHERE book_id = ?";
	            PreparedStatement ps = con.prepareStatement(query);
	            ps.setInt(1, bookId);

	            int rows = ps.executeUpdate();

	            if (rows > 0) {
	                System.out.println("Book returned successfully.");
	            } else {
	                System.out.println("Invalid book ID.");
	            }

	        } catch (SQLException e) {
	            System.out.println("Error returning book: " + e.getMessage());
	        }
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        try {
	            System.out.println("1. Issue Book");
	            System.out.println("2. Return Book");
	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            System.out.print("Enter Book ID: ");
	            int bookId = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    issueBook(bookId);
	                    break;
	                case 2:
	                    returnBook(bookId);
	                    break;
	                default:
	                    System.out.println("Invalid choice.");
	            }

	        } catch (Exception e) {
	            System.out.println("Invalid input: " + e.getMessage());
	        } finally {
	            sc.close();
	        }
	    }
}
