/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author yousef amen
 */

import java.util.ArrayList;
import model.Book;

public class LibraryService {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void displayBooks() {

        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void borrowBook(int id) {

        for (Book book : books) {

            if (book.getId() == id && !book.isBorrowed()) {
                book.borrowBook();
                System.out.println("Book Borrowed Successfully");
                return;
            }
        }

        System.out.println("Book Not Available");
    }

    public void returnBook(int id) {

        for (Book book : books) {

            if (book.getId() == id && book.isBorrowed()) {
                book.returnBook();
                System.out.println("Book Returned");
                return;
            }
        }

        System.out.println("Invalid Operation");
    }
}
