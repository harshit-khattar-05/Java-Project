package library;

public abstract class BorrowableItem extends LibraryItem implements Borrowable {
    private Member borrower;
    private int dueDay;
    private int renewCount;

    protected BorrowableItem(String id, String title) { super(id, title); }

    @Override public boolean isOnLoan() { return borrower != null; }
    @Override public Member getBorrower() { return borrower; }
    @Override public int getDueDay() { return dueDay; }
    @Override public int getRenewCount() { return renewCount; }

    @Override
    public void checkOut(Member member, int dueDay) {
        this.borrower = member;
        this.dueDay = dueDay;
        this.renewCount = 0;
    }

    /** Returning the item clears the loan and resets renewCount to 0. */
    @Override
    public void checkIn() {
        this.borrower = null;
        this.dueDay = 0;
        this.renewCount = 0;
    }

    @Override
    public void renew(int newDueDay) {
        this.dueDay = newDueDay;
        this.renewCount++;
    }

    @Override public boolean isOverdue(int today) { return isOnLoan() && today > dueDay; }
    @Override public int daysLate(int today) { return isOverdue(today) ? today - dueDay : 0; }
    @Override public int fineAsOf(int today) { return daysLate(today) * getFinePerDay(); }

    @Override
    public String getStatus() {
        return isOnLoan()
                ? "ON_LOAN to " + borrower.getId() + " (due day " + dueDay + ")"
                : "AVAILABLE";
    }

    @Override public abstract int getFinePerDay();
}
