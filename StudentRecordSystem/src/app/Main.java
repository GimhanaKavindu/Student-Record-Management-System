package app;

import model.Student;
import datastructures.StudentDatabase;
import datastructures.AdmissionQueue;
import util.MergeSort;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final StudentDatabase db = new StudentDatabase();
    private static final AdmissionQueue admissionQueue = new AdmissionQueue();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": addStudent(); break;
                case "2": deleteStudent(); break;
                case "3": undoDelete(); break;
                case "4": searchStudent(); break;
                case "5": displaySortedById(); break;
                case "6": displaySortedByMarks(); break;
                case "7": addAdmissionRequest(); break;
                case "8": processAdmissionRequest(); break;
                case "9": running = false; break;
                default: System.out.println("Invalid option. Try again.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n===== Student Record Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. Delete Student");
        System.out.println("3. Undo Last Deletion");
        System.out.println("4. Search Student by ID");
        System.out.println("5. Display All Students (sorted by ID - BST)");
        System.out.println("6. Display All Students (sorted by Marks - Merge Sort)");
        System.out.println("7. Add Pending Admission Request");
        System.out.println("8. Process Next Admission Request");
        System.out.println("9. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addStudent() {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Age: ");
        int age = readInt();
        System.out.print("Enter Department: ");
        String department = scanner.nextLine().trim();
        System.out.print("Enter Marks: ");
        double marks = readDouble();

        Student student = new Student(id, name, age, department, marks);
        boolean added = db.addStudent(student);
        System.out.println(added ? "Student added successfully." : "Error: ID already exists.");
    }

    private static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        String id = scanner.nextLine().trim();
        boolean deleted = db.deleteStudent(id);
        System.out.println(deleted ? "Student deleted (can be undone)." : "Student ID not found.");
    }

    private static void undoDelete() {
        if (!db.hasUndoAvailable()) {
            System.out.println("No deletions to undo.");
            return;
        }
        boolean restored = db.undoLastDelete();
        System.out.println(restored ? "Last deletion undone successfully." : "Undo failed.");
    }

    private static void searchStudent() {
        System.out.print("Enter ID to search: ");
        String id = scanner.nextLine().trim();

        long start = System.nanoTime();
        Student hashResult = db.searchByIdHash(id);
        long hashTime = System.nanoTime() - start;

        start = System.nanoTime();
        Student treeResult = db.searchByIdTree(id);
        long treeTime = System.nanoTime() - start;

        if (hashResult == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Found: " + hashResult);
            System.out.printf("HashMap search time: %d ns | BST search time: %d ns%n", hashTime, treeTime);
        }
    }

    private static void displaySortedById() {
        List<Student> students = db.getAllSortedById();
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
            return;
        }
        System.out.println("--- Students sorted by ID (BST in-order traversal) ---");
        for (Student s : students) System.out.println(s);
    }

    private static void displaySortedByMarks() {
        List<Student> students = db.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
            return;
        }
        MergeSort.sortByMarksDescending(students);
        System.out.println("--- Students sorted by Marks (Merge Sort, descending) ---");
        for (Student s : students) System.out.println(s);
    }

    private static void addAdmissionRequest() {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Age: ");
        int age = readInt();
        System.out.print("Enter Department: ");
        String department = scanner.nextLine().trim();
        System.out.print("Enter Marks: ");
        double marks = readDouble();

        Student student = new Student(id, name, age, department, marks);
        admissionQueue.addRequest(student);
        System.out.println("Admission request queued. Position: " + admissionQueue.pendingCount());
    }

    private static void processAdmissionRequest() {
        if (!admissionQueue.hasPending()) {
            System.out.println("No pending admission requests.");
            return;
        }
        Student next = admissionQueue.processNext();
        boolean added = db.addStudent(next);
        System.out.println(added
                ? "Processed and admitted: " + next
                : "Processed request, but ID already existed: " + next.getId());
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, try again: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, try again: ");
            }
        }
    }
}
