package library;

public class ItemNotOnLoanException extends LibraryException {
    public ItemNotOnLoanException(String id) { super("Item is not on loan: " + id); }
}
