package library;

import java.util.Comparator;

/** Utility: reusable sort orders. */
public final class LibraryComparators {
    private LibraryComparators() {}

    public static final Comparator<LibraryItem> BY_TITLE =
            Comparator.comparing((LibraryItem i) -> i.getTitle().toLowerCase())
                      .thenComparing(LibraryItem::getId);

    public static final Comparator<LibraryItem> BY_ID = Comparator.comparing(LibraryItem::getId);

    public static final Comparator<Borrowable> BY_DUE_DAY_THEN_ID =
            Comparator.comparingInt(Borrowable::getDueDay).thenComparing(Borrowable::getId);

    /** Most overdue first, ties broken by item id. */
    public static final Comparator<OverdueEntry> BY_DAYS_LATE_THEN_ID =
            Comparator.comparingInt(OverdueEntry::getDaysLate).reversed()
                      .thenComparing(OverdueEntry::getItemId);
}
