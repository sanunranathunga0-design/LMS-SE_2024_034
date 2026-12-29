package lms.model;

public class Staff extends Member {
    private static final int STAFF_BORROW_LIMIT = 10;
    public Staff(String memberId, String name) {
        super(memberId, name, STAFF_BORROW_LIMIT);
    }

    @Override
    public String toString() {
        return super.toString()+"\n--->>>>Staff\n"+"Member ID = "+getMemberId()+"\nMember Name = "+getName()+"\nLimit = "+STAFF_BORROW_LIMIT+"\nBorrowed Count = "+getBorrowedCount();
    }
}
package lms.model;

public class Staff extends Member {
    private static final int STAFF_BORROW_LIMIT = 10;
    public Staff(String memberId, String name) {
        super(memberId, name, STAFF_BORROW_LIMIT);
    }
}
