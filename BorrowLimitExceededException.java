package library;

public class BorrowLimitExceededException extends LibraryException {
    public BorrowLimitExceededException(String memberId, int max) {
        super("Borrow limit exceeded for " + memberId + " (max " + max + ")");
    }
}
