package library;

public class OverdueEntry {
    private final String itemId;
    private final String memberId;
    private final int daysLate;
    private final int fine;

    public OverdueEntry(String itemId, String memberId, int daysLate, int fine) {
        this.itemId = itemId;
        this.memberId = memberId;
        this.daysLate = daysLate;
        this.fine = fine;
    }

    public String getItemId() { return itemId; }
    public String getMemberId() { return memberId; }
    public int getDaysLate() { return daysLate; }
    public int getFine() { return fine; }

    @Override
    public String toString() {
        return itemId + " | member " + memberId + " | " + daysLate + " day(s) late | fine " + fine;
    }
}
