import java.util.Scanner;
public class StudentManagementSystem {
    static String[] studentNames = new String[100];
    static int[] studentIds = new int[100];
    static int[] studentAges = new int[100];
    static String[] studentGrades = new String[100];
    static int totalStudents = 0;
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int choice = 0;
        do {
            displayMenu();
            choice = getValidIntInput();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    updateStudent();
                    break;
                case 3:
                    viewStudents();
                    break;
                case 4:
                    System.out.println("Exiting Program...");
                    break;
                default:
                    System.out.println("Invalid Choice. Please try again.");
            }
        }while (choice != 4);
    }
    static void displayMenu() {
        System.out.println("\nStudent Management System");
        System.out.println("1. Add Student");
        System.out.println("2. Update Student");
        System.out.println("3. View Students");
        System.out.println("4. Exit");  
        System.out.print("Enter your choice: ");
    }
    static void addStudent() {
        if (totalStudents >= studentNames.length ){
            System.out.println("Storage full. Cannot add more students.");
            return;


        }
        System.out.print("Enter student name:   ");
        String name = scanner.nextLine();


        System.out.print("Enter student ID:     ");
        int id = getValidIntInput();


        System.out.print("Enter student age:    ");
        int age = getValidIntInput();
        scanner.nextLine();


        System.out.print("Enter student grade:  ");
        String grade = scanner.nextLine();


        studentNames[totalStudents] = name;
        studentIds[totalStudents] = id;
        studentAges[totalStudents] = age;
        studentGrades[totalStudents] = grade;


        totalStudents++;


        System.out.println("Student added successfully.");


    }
    static void updateStudent() {
        if (totalStudents == 0) {
            System.out.println("No students to update.");
            return;
        }
        System.out.print("Enter student ID to update: ");
        int searchId = getValidIntInput();
        scanner.nextLine();
        boolean found = false;
        for (int i = 0; i <totalStudents; i++) {
            if (studentIds[i] == searchId) {
                System.out.print("Enter new name: ");
                studentNames[i] = scanner.nextLine();
                System.out.print("Enter new age: ");
                studentAges[i] = getValidIntInput();
                scanner.nextLine();
                System.out.print("Enter new grade: ");
                studentGrades[i] = scanner.nextLine();
                System.out.println("Student updated successfully.");
                found = true;
                break;
            }
        }if (! found) {
            System.out.println("Student with ID " + searchId + " not found.");
        }
       
    }
    static void viewStudents() {
        if (totalStudents == 0) {
            System.out.println("No student records available.");
            return;
        }
        for (int i = 0; i < totalStudents; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            System.out.println("Name: " + studentNames[i]);
            System.out.println("ID: " + studentIds[i]);
            System.out.println("Age: " + studentAges[i]);
            System.out.println("Grade: " + studentGrades[i]);


        }
    }
    static int getValidIntInput() {
        while (! scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            scanner.next();
        }        return scanner.nextInt();
    }
}

