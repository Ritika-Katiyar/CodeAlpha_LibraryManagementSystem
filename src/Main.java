import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    books.add(new Book(id, name, author));
                    System.out.println("Book added successfully!");
                    break;
                case 2:
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        for (Book b : books) {
                            b.displayBook();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();
                    boolean found = false;

                    for (Book b : books) {
                        if (b.bookId == searchId) {
                            b.displayBook();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Book not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter Book ID: ");
                    int issueId = sc.nextInt();
                    boolean issueFound = false;
                    for (Book b : books) {
                        if (b.bookId == issueId) {
                            issueFound = true;
                            if (!b.issued) {
                                b.issued = true;
                                System.out.println("Book issued successfully!");
                            } else {
                                System.out.println("Book already issued.");
                            }
                            break;
                        }
                    }

                    if (!issueFound) {
                        System.out.println("Book not found.");
                    }
                    break;
                case 5:
                    System.out.print("Enter Book ID: ");
                    int returnId = sc.nextInt();
                    boolean returnFound = false;
                    for (Book b : books) {
                        if (b.bookId == returnId) {
                            returnFound = true;
                            if (b.issued) {
                                b.issued = false;
                                System.out.println("Book returned successfully!");
                            } else {
                                System.out.println("Book is already available.");
                            }
                            break;
                        }
                    }
                    if (!returnFound) {
                        System.out.println("Book not found.");
                    }
                    break;
                case 6:
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}