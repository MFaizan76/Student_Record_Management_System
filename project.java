import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("----------------------");
    }
}

class StudentSystem {
    ArrayList<Student> list = new ArrayList<>();

    void addStudent(int r, String n, double m) {

        for (Student s : list) {
            if (s.rollNo == r) {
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

        for (Student s : list) {
            s.display();
        }
    }

    void searchStudent(int roll) {
        for (Student s : list) {
            if (s.rollNo == roll) {
                System.out.println("Student Found:");
                s.display();
                return;
            }
        }
        System.out.println("Student not found!");
    }

    void deleteStudent(int roll) {
        boolean removed = list.removeIf(s -> s.rollNo == roll);

        if (removed) {
            System.out.println(" Student deleted successfully!");
        } else {
            System.out.println(" Student not found!");
        }
    }
}

public class project {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentSystem system = new StudentSystem();

        while (true) {

            System.out.println("\n===== STUDENT RECORD SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll No: ");
                    int r = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String n = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double m = sc.nextDouble();

                    system.addStudent(r, n, m);
                    break;

                case 2:
                    system.displayAll();
                    break;

                case 3:
                    System.out.print("Enter Roll No to search: ");
                    int searchRoll = sc.nextInt();
                    system.searchStudent(searchRoll);
                    break;

                case 4:
                    System.out.print("Enter Roll No to delete: ");
                    int deleteRoll = sc.nextInt();
                    system.deleteStudent(deleteRoll);
                    break;

                case 5:
                    System.out.println(" Exiting program... Thank you!");
                    return;

                default:
                    System.out.println(" Invalid choice! Try again.");
            }
        }
    }
}