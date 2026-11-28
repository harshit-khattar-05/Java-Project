package library;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Library {
    private int today = 0;
    private final TreeMap<String, LibraryItem> items = new TreeMap<>();
    private final HashMap<String, Member> members = new HashMap<>();

    public void addItem(LibraryItem item) { items.put(item.getId(), item); }
    public void addMember(Member member) { members.put(member.getId(), member); }

    /** Borrows an item; returns the due day. */
    public int borrow(String memberId, String itemId) throws LibraryException {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);
        if (!(item instanceof Borrowable)) {
            throw new ItemNotAvailableException(itemId + " is a reference item and cannot be borrowed");
        }
        Borrowable b = (Borrowable) item;
        if (b.isOnLoan()) {
            throw new ItemNotAvailableException(itemId + " is already on loan");
        }
        if (loanCount(member) >= member.getMaxItems()) {
            throw new BorrowLimitExceededException(memberId, member.getMaxItems());
        }
        int due = today + member.getLoanPeriod();
        b.checkOut(member, due);
        return due;
    }

    /** Returns an item; gives back the fine owed (0 if on time). */
    public int returnItem(String itemId) throws LibraryException {
        LibraryItem item = findItem(itemId);
        if (!(item instanceof Borrowable) || !((Borrowable) item).isOnLoan()) {
            throw new ItemNotOnLoanException(itemId);
        }
        Borrowable b = (Borrowable) item;
        int fine = b.fineAsOf(today);
        b.checkIn();
        return fine;
    }

    /** Renews once per loan, and only if not overdue; returns the new due day. */
    public int renew(String itemId) throws LibraryException {
        LibraryItem item = findItem(itemId);
        if (!(item instanceof Borrowable) || !((Borrowable) item).isOnLoan()) {
            throw new ItemNotOnLoanException(itemId);
        }
        Borrowable b = (Borrowable) item;
        if (b.isOverdue(today)) {
            throw new RenewalNotAllowedException(itemId + " is overdue and cannot be renewed");
        }
        if (b.getRenewCount() >= 1) {
            throw new RenewalNotAllowedException(itemId + " has already been renewed");
        }
        int newDue = b.getDueDay() + b.getBorrower().getLoanPeriod();
        b.renew(newDue);
        return newDue;
    }

    /** Moves the clock forward; returns the new day. */
    public int advance(int days) {
        if (days < 0) throw new IllegalArgumentException("days must be >= 0");
        today += days;
        return today;
    }

    public List<LibraryItem> search(String text) {
        List<LibraryItem> out = new ArrayList<>();
        for (LibraryItem i : items.values()) {
            if (i.matches(text)) out.add(i);
        }
        out.sort(LibraryComparators.BY_TITLE);
        return out;
    }

    public List<Borrowable> loansOf(String memberId) throws LibraryException {
        Member member = findMember(memberId);
        List<Borrowable> out = new ArrayList<>();
        for (LibraryItem i : items.values()) {
            if (i instanceof Borrowable) {
                Borrowable b = (Borrowable) i;
                if (b.isOnLoan() && b.getBorrower() == member) out.add(b);
            }
        }
        out.sort(LibraryComparators.BY_DUE_DAY_THEN_ID);
        return out;
    }

    public List<OverdueEntry> overdue() {
        List<OverdueEntry> out = new ArrayList<>();
        for (LibraryItem i : items.values()) {
            if (i instanceof Borrowable) {
                Borrowable b = (Borrowable) i;
                if (b.isOverdue(today)) {
                    out.add(new OverdueEntry(b.getId(), b.getBorrower().getId(),
                            b.daysLate(today), b.fineAsOf(today)));
                }
            }
        }
        out.sort(LibraryComparators.BY_DAYS_LATE_THEN_ID);
        return out;
    }

    public Collection<LibraryItem> inventory() { return items.values(); }

    public int getToday() { return today; }

    private int loanCount(Member member) {
        int n = 0;
        for (Map.Entry<String, LibraryItem> e : items.entrySet()) {
            if (e.getValue() instanceof Borrowable) {
                Borrowable b = (Borrowable) e.getValue();
                if (b.isOnLoan() && b.getBorrower() == member) n++;
            }
        }
        return n;
    }

    private LibraryItem findItem(String id) throws ItemNotFoundException {
        LibraryItem item = items.get(id);
        if (item == null) throw new ItemNotFoundException(id);
        return item;
    }

    private Member findMember(String id) throws MemberNotFoundException {
        Member m = members.get(id);
        if (m == null) throw new MemberNotFoundException(id);
        return m;
    }
}
