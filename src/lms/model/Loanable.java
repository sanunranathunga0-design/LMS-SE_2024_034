package lms.model;

public interface Loanable {
    public void loan(Member member);
    public void returnItem();
}