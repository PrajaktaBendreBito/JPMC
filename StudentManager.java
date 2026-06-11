import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    private String name;
    private int age;
    private String grade;

    public Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
 
    public String getGrade() {
        return grade;
    }
 
    public int getAge() {
        return age;
    }
 
    public String getGrade() {
        return grade;
    }
 
    public void setAge(int age) {
        this.age = age;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void displayStudent() {
        System.out.println("Name  : " + name);
        System.out.println("Age   : " + age);
        System.out.println("Grade : " + grade);
        System.out.println("----------------------");
    }
}

public class StudentManager {

    private static final List<Student> students = new ArrayList<>();

    public static void addStudent(Scanner sc) {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter grade: ");
        String grade = sc.nextLine();

        Student student = new Student(name, age, grade);
        students.add(student);
 
        System.out.println("Student added successfully!\n");
    }
 
    public static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.\n");
            return;
        }
 
        System.out.println("\n--- Student List ---");
        for (Student student : students) {
            student.displayStudent();
        }
    }
 
    public static void searchStudent(Scanner sc) {
        System.out.print("Enter name to search: ");
        String searchName = sc.nextLine();
 
        boolean found = false;
 
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(searchName)) {
                System.out.println("\nStudent Found:");
            student.displayStudent();
            found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found.\n");
        }
    }

    public static void menu() {
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Exit");
        System.out.print("Choose option: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            menu();
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent(sc);
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice\n");
            }

        } while (choice != 4);

        sc.close();
    }
}