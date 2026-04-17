package com.polymorphism;

import java.util.Arrays;
import java.util.Scanner;

public class Main extends Library {


    public static void main(String[] args) {
        String[] addedBooks = {};
        Scanner sc = new Scanner(System.in);
        Library obj = new Library();
        System.out.println(obj);
        System.out.println("-----Welcome to Library-----");
        while (true) {
            System.out.println("Choose the operation you want to execute");
            System.out.println("1-AddBook, 2-BorrowBook, 3-ReturnBook, 4-Display Available Books ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("1-With Title only, 2-with both Title and Author");
                    int choice1 = Integer.parseInt(sc.nextLine());
                    switch (choice1) {
                        case 1:
                            System.out.println("Enter the number of Books you want to add.");
                            String book1[] = new String[Integer.parseInt(sc.nextLine())];
                            System.out.println("Enter the name of book");
                            for (int i = 0; i <= book1.length - 1; i++) {
                                book1[i] = sc.nextLine();
                            }
                            System.out.println("Books added successfully");
                            obj.addBook(Arrays.toString(book1));
                            break;
                        case 2:
                            System.out.println("Enter the number of Books you want to add.");
                            String book[] = new String[Integer.parseInt(sc.nextLine())];
                            String author[] = new String[book.length];
                            System.out.println("Enter the name of book");
                            for (int i = 0; i <= book.length - 1; i++) {
                                book[i] = sc.nextLine();
                                author[i] = sc.nextLine();
                            }
                            System.out.println("Books added successfully");
                            obj.addBook(Arrays.toString(book), Arrays.toString(author));
                            break;
                        default:
                            break;
                    }

                    break;
                case 2:
                    System.out.println("Enter the title of Book you want to search.");
                    String[] title = new String[]{sc.nextLine()};
                    obj.borrowBook( title);
                    break;
                case 3:
                    obj.returnBook("");
                    break;
                case 4:
                    String result= Arrays.toString(obj.getBookWithAuthor())+Arrays.toString(obj.getBookWithoutAuthor());
                    System.out.println(result);
                    break;
                default:
                    System.out.println("Invalid Choice");
                    break;

            }
        }
    }
}
