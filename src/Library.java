import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<Book> books = new ArrayList<>();
    private final File storage;

    public Library(String path) {
        this.storage = new File(path);
        load();
    }

    private void load() {
        if (!storage.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(storage))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) books.add(Book.fromFileLine(line));
            }
        } catch (IOException e) {
            System.out.println("Unable to read data file: " + e.getMessage());
        }
    }

    private void save() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(storage))) {
            for (Book b : books) writer.println(b.toFileLine());
        } catch (IOException e) {
            System.out.println("Unable to save data: " + e.getMessage());
        }
    }

    private int nextId() {
        int max = 0;
        for (Book b : books) max = Math.max(max, b.getId());
        return max + 1;
    }

    private Book find(int id) {
        for (Book b : books) if (b.getId() == id) return b;
        return null;
    }

    public void addBook(String title, String author) {
        books.add(new Book(nextId(), title, author, false, "-"));
        save();
        System.out.println("Book added successfully.");
    }

    public void removeBook(int id) {
        Book b = find(id);
        if (b == null) {
            System.out.println("Book not found.");
        } else if (b.isIssued()) {
            System.out.println("Cannot remove a book that is currently issued.");
        } else {
            books.remove(b);
            save();
            System.out.println("Book removed.");
        }
    }

    public void issueBook(int id, String member) {
        Book b = find(id);
        if (b == null) {
            System.out.println("Book not found.");
        } else if (b.isIssued()) {
            System.out.println("Book is already issued to " + b.getIssuedTo() + ".");
        } else {
            b.issue(member);
            save();
            System.out.println("Book issued to " + member + ".");
        }
    }

    public void returnBook(int id) {
        Book b = find(id);
        if (b == null) {
            System.out.println("Book not found.");
        } else if (!b.isIssued()) {
            System.out.println("This book was not issued.");
        } else {
            b.giveBack();
            save();
            System.out.println("Book returned.");
        }
    }

    public void search(String keyword) {
        String k = keyword.toLowerCase();
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(k) || b.getAuthor().toLowerCase().contains(k)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("No matching books found.");
    }

    public void listAll() {
        if (books.isEmpty()) {
            System.out.println("The library is empty.");
            return;
        }
        System.out.printf("%-5s %-30s %-22s %s%n", "ID", "Title", "Author", "Status");
        System.out.println("-".repeat(75));
        for (Book b : books) System.out.println(b);
    }
}
