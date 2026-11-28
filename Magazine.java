package library;

public class Magazine extends BorrowableItem {
    private final String issue;

    public Magazine(String id, String title, String issue) {
        super(id, title);
        this.issue = issue;
    }

    public String getIssue() { return issue; }
    @Override public int getFinePerDay() { return 1; }
    @Override public ItemType getType() { return ItemType.MAGAZINE; }

    @Override
    public boolean matches(String text) {
        return super.matches(text) || issue.toLowerCase().contains(text.toLowerCase());
    }
}
