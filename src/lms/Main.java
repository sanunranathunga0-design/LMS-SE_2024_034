package lms;

import lms.model.*;
import lms.service.Library;

public class Main{
    static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("B001", "Harry Potter", "J K Rowling");
        Book b2 = new Book("B004", "The Lightning Thief", "Rick Riordan");
        DVD d1 = new DVD("D001", "Introduction to Algorithms", 145);

        library.addItem(b1);
        library.addItem(b2);
        library.addItem(d1);
        library.addMember(new Student("M000-0798", "Sandun"));
        library.addMember(new Staff("M00-0850", "Kamal"));

        library.listItems();
        library.listMembers();

        library.printAllLateFees(3);

        library.streamIfPossible(d1);
        library.streamIfPossible(b1);

import lms.model.Book;
import lms.model.Member;
import lms.service.Library;

public class Main{
    public static void main(String[] args) {
        Library library=new Library();

        library.addBook(new Book("Harry Potter","J K Rowling" ,"1002-3001"));
        library.addBook(new Book("The Lightning Thief","Rick Riordan","1002.3008"));

        library.addMember(new Member("M000-0798","Sandun"));
        library.addMember(new Member("M00-0850","Kamal"));

        library.listBooks();
        library.listmember();

        try {
            library.addMember(new Member("","Kasun"));
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Error -:"+e);
        }
    }

}