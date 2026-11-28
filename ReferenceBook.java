package library;

public class ReferenceBook extends LibraryItem {
    private final String author;

    public ReferenceBook(String id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    public String getAuthor() { return author; }
    @Override public ItemType getType() { return ItemType.REFERENCE; }
    @Override public String getStatus() { return "NOT_BORROWABLE"; }

    @Override
    public boolean matches(String text) {
        return super.matches(text) || author.toLowerCase().contains(text.toLowerCase());
    }
}
