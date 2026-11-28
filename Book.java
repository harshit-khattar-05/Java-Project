package library;

public class Book extends BorrowableItem {
    private final String author;

    public Book(String id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    public String getAuthor() { return author; }
    @Override public int getFinePerDay() { return 2; }
    @Override public ItemType getType() { return ItemType.BOOK; }

    @Override
    public boolean matches(String text) {
        return super.matches(text) || author.toLowerCase().contains(text.toLowerCase());
    }
}
