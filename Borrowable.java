package library;

public interface Borrowable {
    String getId();
    String getTitle();
    int getFinePerDay();
    boolean isOnLoan();
    Member getBorrower();
    int getDueDay();
    int getRenewCount();
    void checkOut(Member member, int dueDay);
    void checkIn();
    void renew(int newDueDay);
    boolean isOverdue(int today);
    int daysLate(int today);
    int fineAsOf(int today);
}
