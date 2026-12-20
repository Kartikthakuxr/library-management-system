public class Book {
    private final int id;
    private final String title;
    private final String author;
    private boolean issued;
    private String issuedTo;

    public Book(int id, String title, String author, boolean issued, String issuedTo) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = issued;
        this.issuedTo = issuedTo;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return issued; }
    public String getIssuedTo() { return issuedTo; }

    public void issue(String member) {
        this.issued = true;
        this.issuedTo = member;
    }

    public void giveBack() {
        this.issued = false;
        this.issuedTo = "-";
    }

    public String toFileLine() {
        return id + "|" + title + "|" + author + "|" + issued + "|" + issuedTo;
    }

    public static Book fromFileLine(String line) {
        String[] p = line.split("\\|");
        return new Book(Integer.parseInt(p[0]), p[1], p[2], Boolean.parseBoolean(p[3]), p[4]);
    }

    @Override
    public String toString() {
        String status = issued ? "Issued to " + issuedTo : "Available";
        return String.format("%-5d %-30s %-22s %s", id, title, author, status);
    }
}
