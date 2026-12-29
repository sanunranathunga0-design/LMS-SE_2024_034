package lms;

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