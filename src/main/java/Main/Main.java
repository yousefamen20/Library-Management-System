/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author yousef amen
 */

import java.util.Scanner;
import model.Book;
import service.LibraryService;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        LibraryService library = new LibraryService();

        while (true) {

            System.out.print("\n===== Library System =====");
            System.out.println("\n==========================");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.println("==========================");


            int choice = input.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Title: ");
                    String title = input.nextLine();

                    System.out.print("Enter Author: ");
                    String author = input.nextLine();

                    library.addBook(new Book(id, title, author));

                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    int borrowId = input.nextInt();

                    library.borrowBook(borrowId);

                    break;

                case 4:

                    System.out.print("Enter Book ID: ");
                    int returnId = input.nextInt();

                    library.returnBook(returnId);

                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
