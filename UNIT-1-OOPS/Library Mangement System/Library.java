import java.util.*;
import java.io.*;

class LibraryManagement {
    int time;
    String bookname;
    int booknumber;
    String author;

    LibraryManagement(int time, String bookname, int booknumber, String author) {
        this.time = time;
        this.bookname = bookname;
        this.booknumber = booknumber;
        this.author = author;
    }

    void displayLibraryManagement() {
        System.out.println("Library Details:");
        System.out.println("Time: " + time);
        System.out.println("Bookname: " + bookname);
        System.out.println("Booknumber: " + booknumber);
        System.out.println("Author: " + author);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int time;
        String bookname;
        int booknumber;
        String author;

        System.out.println("Enter The Time:");
        time = s.nextInt();
        s.nextLine();

        System.out.println("Enter The Bookname:");
        bookname = s.nextLine();

        System.out.println("Enter The Booknumber:");
        booknumber = s.nextInt();
        s.nextLine();

        System.out.println("Enter The Author:");
        author = s.nextLine();

        LibraryManagement l1 = new LibraryManagement(time, bookname, booknumber, author);
        l1.displayLibraryManagement();
    }
}