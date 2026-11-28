package library;

public abstract class LibraryItem {
    private final String id;
    private final String title;

    protected LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }

    /** Case-insensitive match on id or title (subclasses add more fields). */
    public boolean matches(String text) {
        String t = text.toLowerCase();
        return id.toLowerCase().contains(t) || title.toLowerCase().contains(t);
    }

    public abstract ItemType getType();
    public abstract String getStatus();

    @Override
    public String toString() {
        return getId() + " | " + getType() + " | " + getTitle() + " | " + getStatus();
    }
}
