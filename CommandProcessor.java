package library;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Reads text commands, calls the Library, and turns results/errors into messages. */
public class CommandProcessor {
    private final Library library;

    public CommandProcessor(Library library) { this.library = library; }

    public void run(Scanner in) {
        System.out.println("Library Management System. Type HELP for commands.");
        while (in.hasNextLine()) {
            String line = in.nextLine().trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            if (line.equalsIgnoreCase("EXIT") || line.equalsIgnoreCase("QUIT")) {
                System.out.println("Bye!");
                return;
            }
            System.out.println(process(line));
        }
    }

    public String process(String line) {
        List<String> t = tokenize(line);
        if (t.isEmpty()) return "";
        String cmd = t.get(0).toUpperCase();
        try {
            switch (cmd) {
                case "HELP":
                    return help();
                case "ADD_MEMBER": {
                    need(t, 4, "ADD_MEMBER <id> <name> <STUDENT|STAFF|FACULTY>");
                    MemberType type = MemberType.valueOf(t.get(3).toUpperCase());
                    library.addMember(MemberFactory.create(t.get(1), t.get(2), type));
                    return "Added member " + t.get(1);
                }
                case "ADD_BOOK":
                    need(t, 4, "ADD_BOOK <id> <title> <author>");
                    library.addItem(new Book(t.get(1), t.get(2), t.get(3)));
                    return "Added book " + t.get(1);
                case "ADD_MAGAZINE":
                    need(t, 4, "ADD_MAGAZINE <id> <title> <issue>");
                    library.addItem(new Magazine(t.get(1), t.get(2), t.get(3)));
                    return "Added magazine " + t.get(1);
                case "ADD_REFERENCE":
                    need(t, 4, "ADD_REFERENCE <id> <title> <author>");
                    library.addItem(new ReferenceBook(t.get(1), t.get(2), t.get(3)));
                    return "Added reference book " + t.get(1);
                case "BORROW": {
                    need(t, 3, "BORROW <memberId> <itemId>");
                    int due = library.borrow(t.get(1), t.get(2));
                    return t.get(2) + " borrowed by " + t.get(1) + ", due day " + due;
                }
                case "RETURN": {
                    need(t, 2, "RETURN <itemId>");
                    int fine = library.returnItem(t.get(1));
                    return t.get(1) + " returned" + (fine > 0 ? ", fine due: " + fine : ", no fine");
                }
                case "RENEW": {
                    need(t, 2, "RENEW <itemId>");
                    int due = library.renew(t.get(1));
                    return t.get(1) + " renewed, new due day " + due;
                }
                case "ADVANCE": {
                    need(t, 2, "ADVANCE <days>");
                    int day = library.advance(Integer.parseInt(t.get(1)));
                    return "Today is now day " + day;
                }
                case "SEARCH": {
                    need(t, 2, "SEARCH <text>");
                    return lines(library.search(t.get(1)), "No matches");
                }
                case "LOANS": {
                    need(t, 2, "LOANS <memberId>");
                    List<String> out = new ArrayList<>();
                    for (Borrowable b : library.loansOf(t.get(1))) {
                        out.add(b.getId() + " | " + b.getTitle() + " | due day " + b.getDueDay()
                                + " | renewed " + b.getRenewCount() + "x");
                    }
                    return lines(out, "No active loans");
                }
                case "OVERDUE":
                    return lines(library.overdue(), "Nothing overdue");
                case "INVENTORY":
                    return lines(new ArrayList<>(library.inventory()), "Library is empty");
                default:
                    return "Unknown command: " + cmd + " (type HELP)";
            }
        } catch (LibraryException e) {
            return "Error: " + e.getMessage();
        } catch (IllegalArgumentException e) {
            return "Invalid input: " + e.getMessage();
        }
    }

    private static void need(List<String> t, int n, String usage) {
        if (t.size() < n) throw new IllegalArgumentException("usage: " + usage);
    }

    private static String lines(List<?> list, String empty) {
        if (list.isEmpty()) return empty;
        StringBuilder sb = new StringBuilder();
        for (Object o : list) {
            if (sb.length() > 0) sb.append('\n');
            sb.append(o);
        }
        return sb.toString();
    }

    /** Splits on spaces but keeps "quoted phrases" together. */
    static List<String> tokenize(String line) {
        List<String> out = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean inQuotes = false;
        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (Character.isWhitespace(c) && !inQuotes) {
                if (cur.length() > 0) { out.add(cur.toString()); cur.setLength(0); }
            } else {
                cur.append(c);
            }
        }
        if (cur.length() > 0) out.add(cur.toString());
        return out;
    }

    private static String help() {
        return String.join("\n",
            "Commands (use \"quotes\" for multi-word values):",
            "  ADD_MEMBER <id> <name> <STUDENT|STAFF|FACULTY>",
            "  ADD_BOOK <id> <title> <author>",
            "  ADD_MAGAZINE <id> <title> <issue>",
            "  ADD_REFERENCE <id> <title> <author>",
            "  BORROW <memberId> <itemId>",
            "  RETURN <itemId>",
            "  RENEW <itemId>",
            "  ADVANCE <days>",
            "  SEARCH <text>",
            "  LOANS <memberId>",
            "  OVERDUE",
            "  INVENTORY",
            "  EXIT");
    }
}
