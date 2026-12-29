package lms.model;

public class LibraryItem {
    private String id;
    private String title;
    private boolean isBorrowed;
    public LibraryItem(String id, String title)
    {
        setId(id);
        setTitle(title);
        this.isBorrowed=false;
    }
    public void setTitle(String title) {
        if(title==null || title.isBlank())
        {
            throw new IllegalArgumentException("Title can not be a Blank");
        }
        this.title = title;
    }
    public void setId(String id) {
        if(id==null || id.isBlank())
        {
            throw new IllegalArgumentException("Id can not be a Blank");
        }
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }
    public boolean isBorrowed()
    {
        return isBorrowed;
    }
    public void borrowItem()
    {
        this.isBorrowed=true;
    }
    public void returnItem()
    {
        this.isBorrowed=false;
    }
    public double calculateLateFee(int daysLate)
    {
        return daysLate * 10.0;
    }

    @Override
    public String toString() {
        return "ID = "+id+" \nTitle = "+title+"\nBorrow Status isBorrowed= "+isBorrowed ;
    }
}
package lms.model;

import lms.exception.ItemNotAvailableException;

public abstract class LibraryItem implements Loanable {
    private String id;
    private String title;
    private boolean isBorrowed;
    private Member borrower;   // who currently has it (null if on the shelf)

    public LibraryItem(String id, String title) {
        setId(id);
        setTitle(title);
        this.isBorrowed = false;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public boolean isBorrowed() { return isBorrowed; }

    public void setId(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Id cannot be blank");
        this.id = id;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title cannot be blank");
        this.title = title;
    }


    @Override
    public void loan(Member member) throws ItemNotAvailableException {
        if (isBorrowed) {
            throw new ItemNotAvailableException(title + " is already on loan.");
        }
        if (member.getBorrowedCount() >= member.getMaxBorrowLimit()) {
            throw new ItemNotAvailableException(member.getName()
                    + " has reached the limit of " + member.getMaxBorrowLimit() + " items.");
        }
        isBorrowed = true;
        borrower = member;
        member.incrementBorrowedCount();
    }

    @Override
    public void returnItem() throws ItemNotAvailableException {
        if (!isBorrowed) {
            throw new ItemNotAvailableException(title + " is not on loan.");
        }
        borrower.decrementBorrowedCount();   // free the member's slot
        borrower = null;
        isBorrowed = false;
    }

    public Member getBorrower() { return borrower; }

    public abstract double calculateLateFee(int daysLate);

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id='" + id + "', title='" + title + "', borrowed=" + isBorrowed + "}";
    }
}
