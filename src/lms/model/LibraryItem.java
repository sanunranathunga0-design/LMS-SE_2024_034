package lms.model;

public abstract class LibraryItem implements Loanable{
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

    @Override
    public void loan(Member member) {
        if (isBorrowed) {
            System.out.println(title + " is already on loan.");
        } else if (member.getBorrowedCount() >= member.getMaxBorrowLimit()) {
            System.out.println(member.getName() + " has reached the limit of " + member.getMaxBorrowLimit() + " items.");
        } else {
            isBorrowed = true;
            member.incrementBorrowedCount();
            System.out.println(title + " loaned to " + member.getName());
        }
    }


    public void returnItem()
    {
        this.isBorrowed=false;
    }
    public abstract double calculateLateFee(int daysLate);

    @Override
    public String toString() {
        return "ID = "+id+" \nTitle = "+title+"\nBorrow Status isBorrowed= "+isBorrowed ;
    }
}
