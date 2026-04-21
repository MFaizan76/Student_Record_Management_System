import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String rollNo;
    String name;
    double marks;

    Student(String rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        
    }
}

class StudentSystem {
    ArrayList<Student> list = new ArrayList<>();

    void addStudent(String r, String n, double m) {
        for (Student s : list) {
            if (s.rollNo.equals(r)) {
                System.out.println("Student with this roll number already exists!");
                return;
            }
        }

        list.add(new Student(r, n, m));
        System.out.println("Student added successfully!");
    }

    void displayAll() {
        if (list.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        System.out.println("\nSTUDENT RECORDS");
        System.out.println("+" + "-".repeat(20) + "+" + "-".repeat(25) + "+" + "-".repeat(10) + "+");
        System.out.printf("| %-18s | %-23s | %-8s |\n", "Roll Number", "Name", "Marks");
        System.out.println("+" + "-".repeat(20) + "+" + "-".repeat(25) + "+" + "-".repeat(10) + "+");

        for (Student s : list) {
            System.out.printf("| %-18s | %-23s | %-8.2f |\n", s.rollNo, s.name, s.marks);
        }

        System.out.println("+" + "-".repeat(20) + "+" + "-".repeat(25) + "+" + "-".repeat(10) + "+");
        System.out.println("Total Students: " + list.size());
    }

    void searchStudent(String roll) {
        if (list.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }
        
        for (Student s : list) {
            if (s.rollNo.equals(roll)) {
                System.out.println("\nStudent Found:");
                System.out.println("+" + "-".repeat(20) + "+" + "-".repeat(25) + "+" + "-".repeat(10) + "+");
                System.out.printf("| %-18s | %-23s | %-8s |\n", "Roll Number", "Name", "Marks");
                System.out.println("+" + "-".repeat(20) + "+" + "-".repeat(25) + "+" + "-".repeat(10) + "+");
                System.out.printf("| %-18s | %-23s | %-8.2f |\n", s.rollNo, s.name, s.marks);
                System.out.println("+" + "-".repeat(20) + "+" + "-".repeat(25) + "+" + "-".repeat(10) + "+");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    void deleteStudent(String roll) {
        if (list.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }
        
        boolean removed = list.removeIf(s -> s.rollNo.equals(roll));

        if (removed) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
}

public class project{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentSystem system = new StudentSystem();

        while (true) {

            System.out.println("\n" + "=".repeat(35));
            System.out.println("   STUDENT RECORD SYSTEM");
            System.out.println("=".repeat(35));
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = 0;
            
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); 
            } else {
                System.out.println("Invalid input! Please enter a number between 1-5.");
                sc.nextLine(); 
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll No: ");
                    String r = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String n = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    
                    double m = 0;
                    if (sc.hasNextDouble()) {
                        m = sc.nextDouble();
                        sc.nextLine(); 
                    } else {
                        System.out.println("Invalid marks! Please enter a valid number.");
                        sc.nextLine(); 
                        break;
                    }

                    system.addStudent(r, n, m);
                    break;

                case 2:
                    system.displayAll();
                    break;

                case 3:
                    System.out.print("Enter Roll No to search: ");
                    String searchRoll = sc.nextLine();
                    system.searchStudent(searchRoll);
                    break;

                case 4:
                    System.out.print("Enter Roll No to delete: ");
                    String deleteRoll = sc.nextLine();
                    system.deleteStudent(deleteRoll);
                    break;

                case 5:
                    System.out.println("\nExiting program... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please enter a number between 1-5.");
            }
        }
    }
} 