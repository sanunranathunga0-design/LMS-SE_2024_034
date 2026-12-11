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
