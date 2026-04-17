package com.polymorphism;

import java.util.Arrays;

public class Library {
    private  static String[] bookWithAuthor;
    private static String[] bookWithoutAuthor;
    boolean isborrowed = false;

    public void addBook(String title) {
        bookWithoutAuthor = new String[]{title};
        System.out.println(Arrays.toString(bookWithoutAuthor));
    }

    public void addBook(String title, String author) {
        bookWithAuthor = new String[]{title + author};

        System.out.println(bookWithAuthor);
    }

    public void borrowBook(String[] title) {

        for (int i = 0; i < bookWithoutAuthor.length; i++) {
            System.out.println(bookWithoutAuthor[0]+Arrays.toString(title));

            if (  bookWithoutAuthor[i].equalsIgnoreCase(Arrays.toString(title))) {
                System.out.println("Book Borrowed : " + bookWithoutAuthor[i]);
                isborrowed = true;
            }
        }
        if (!isborrowed) {
            System.out.println("Book not found");
        }
    }

    public void borrowBook(String[] books, String title, String borrower) {

    }

    public void returnBook(String title) {

    }

    public void displayAvailableBook() {

    }

    public String[] getBookWithAuthor() {
        return bookWithAuthor;
    }

    public String[] getBookWithoutAuthor() {
        return bookWithoutAuthor;
    }

}
