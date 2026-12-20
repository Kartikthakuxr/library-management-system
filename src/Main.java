import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(String prompt) {
        String value;
        do {
            System.out.print(prompt);
            value = in.nextLine().trim().replace("|", "");
        } while (value.isEmpty());
        return value;
    }

    public static void main(String[] args) {
        Library library = new Library("books.txt");
        boolean running = true;

        while (running) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Books");
            System.out.println("6. View All Books");
            System.out.println("7. Exit");

            switch (readInt("Choose an option: ")) {
                case 1 -> library.addBook(readText("Title: "), readText("Author: "));
                case 2 -> library.removeBook(readInt("Book ID: "));
                case 3 -> library.issueBook(readInt("Book ID: "), readText("Member name: "));
                case 4 -> library.returnBook(readInt("Book ID: "));
                case 5 -> library.search(readText("Keyword: "));
                case 6 -> library.listAll();
                case 7 -> {
                    System.out.println("Goodbye.");
                    running = false;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }
}
