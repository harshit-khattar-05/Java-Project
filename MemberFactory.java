package library;

/** Utility: builds the right Member subclass for a MemberType. */
public final class MemberFactory {
    private MemberFactory() {}

    public static Member create(String id, String name, MemberType type) {
        switch (type) {
            case STUDENT: return new Student(id, name);
            case STAFF:   return new Staff(id, name);
            case FACULTY: return new Faculty(id, name);
            default: throw new IllegalArgumentException("Unknown member type: " + type);
        }
    }
}
