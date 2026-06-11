import java.util.Scanner;
import java.util.ArrayList;
public class LibrarySystem {
    // Lists to store book details
    static ArrayList<String> title = new ArrayList<>();
    static ArrayList<String> author = new ArrayList<>();
    static ArrayList<Integer> quantities = new ArrayList<>();
    static ArrayList<Integer> borrowed = new ArrayList<>();

    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        // Main menu loop (runs until user chooses Exit) the program
        do {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Books");
            System.out.println("2. Borrow Books");
            System.out.println("3. Return Books");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            try {
                // Convert user input to integer and handle menu choices
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        borrowBook();
                        break;
                    case 3:
                        returnBook();
                        break;
                    case 4:
                        System.out.println("Exiting the program. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");


                }
            }catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                choice = 0; 
            }
        }while (choice != 4); 

    }
    public static void addBook() {
        // Prompt user for book details and add to library system
        System.out.print("Enter book title: ");
        String booktitle = scanner.nextLine();
        System.out.print("Enter book author: ");
        String bookauthor = scanner.nextLine();
        System.out.print("Enter book quantity: ");
        try {
            // Validate quantity input and ensure it's a positive integer before adding or updating book details
            int quantity = Integer.parseInt(scanner.nextLine());
            if (quantity <= 0) {
                System.out.println("Quantity must be a positive integer.");
                return;
            }
            int index = findBook(booktitle);
            if (index != -1) {
                quantities.set(index, quantities.get(index)+ quantity);
                System.out.println("Book already exists. Quantity updated.");
                System.out.println("Total copies of " + booktitle + " available: " + quantities.get(index));
            } else {
                title.add(booktitle);
                author.add(bookauthor);
                quantities.add(quantity);
                borrowed.add(0);
                System.out.println("Book added successfully.");
                System.out.println("Total copies of " + booktitle + " available: " + quantity);

            }
            } catch (Exception e) {
                System.out.println("Invalid input. Quantity must be a number.");
            }
    }
    public static void borrowBook() {
        // Check if library is empty before allowing borrowing
        if (title.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }
        // Prompt user for book title and quantity to borrow, then update library system accordingly
        System.out.print("Enter title: ");
        String booktitle = scanner.nextLine();
        System.out.print("Enter book quantity: ");
        try {
            int quantity = Integer.parseInt(scanner.nextLine());
            int index = findBook(booktitle);
            if (index == -1) {
                System.out.print("Book not found.");
                return;
            }
            if (quantity <= 0) {
                System.out.println("Invalid quantity.");
                return;

            }
            if (quantities.get(index) >= quantity) {
                quantities.set(index, quantities.get(index) - quantity);
                borrowed.set(index, borrowed.get(index) + quantity);

                System.out.println("Book borrowed successfully.");
                System.out.println("Remaining copies: " + quantities.get(index));
                System.out.println("Total borrowed: " + borrowed.get(index));
            }else {
                System.out.println("Not enough quantity available.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Quantity must be a number.");
        }
    }
    public static void returnBook() {
        // Check if library is empty before allowing returning
        System.out.println("Enter title: ");
        String booktitle = scanner.nextLine();
        System.out.println("Enter book quantity: ");
        try {
            // Prompt user for book title and quantity to return, then update library system accordingly
            int quantity = Integer.parseInt(scanner.nextLine());
            int index = findBook(booktitle);
            if (index == -1) {
                System.out.println("This book does not belong to this library.");
                return;
            }
            if (quantity <=0) {
                System.out.println("Invalid quantity.");
                return;
            }
            if (borrowed.get(index) < quantity) {
                System.out.println("Error: You cannot return more books than borrowed.");
                return;
            }
            // Update quantities and borrowed lists based on returned books
            quantities.set(index, quantities.get(index) + quantity);
            borrowed.set(index, borrowed.get(index) - quantity);

            System.out.println("Book returned successfully.");
            System.out.println("Updated copies: " + quantities.get(index));
            System.out.println("Remaining borrowed: " + borrowed.get(index));
                        
        }catch (Exception e) {
            System.out.println("Invalid input. Quantity must be a number.");
        }
    }
    
    // Helper method to find book index by title (case-insensitive)
    public static int findBook(String booktitle){
        for (int i = 0; i < title.size(); i++) {
            if (title.get(i).equalsIgnoreCase(booktitle)) {
                return i;
            }
        }
        return -1;
    }
}

