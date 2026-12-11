package lms.model;

public interface Reservable {
    public void reserve(Member member);
    public void cancelReservation();
    public boolean isReserved();
}
