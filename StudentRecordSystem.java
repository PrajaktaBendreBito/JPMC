import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentRecordSystem {

    private static Map<Integer, Student> studentMap = new HashMap<>();

    public static void main(String[] args) {

        addStudent(101, "John", "Computer Science", 8.5);
        addStudent(102, "Alice", "Mechanical", 7.8);
        addStudent(103, "Bob", "Electronics", 9.1);

        displayStudents();

        updateGPA(102, 8.4);

        Student student = getStudent(103);
        if (student != null) {
            System.out.println("\nStudent Found:");
            System.out.println(student);
        }

        removeStudent(101);

        System.out.println("\nAfter Removal:");
        displayStudents();
    }

    public static void addStudent(int id, String name, String department, double gpa) {
        Student student = new Student(id, name, department, gpa);
        studentMap.put(id, student);
    }

    public static Student getStudent(int id) {
        return studentMap.get(id);
    }

    public static void updateGPA(int id, double newGpa) {
        Student student = studentMap.get(id);

        if (student != null) {
            student.setGpa(newGpa);
            System.out.println("GPA updated for student: " + student.getName());
        } else {
            System.out.println("Student not found");
        }
    }

    public static void removeStudent(int id) {
        if (studentMap.containsKey(id)) {
            studentMap.remove(id);
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Student ID not found.");
        }
    }

    public static void displayStudents() {

        System.out.println("\nStudent Records");
        System.out.println("-------------------------");

        for (Student student : studentMap.values()) {
            System.out.println(student);
        }
    }
}

class Student {

    private int id;
    private String name;
    private String department;
    private double gpa;

    public Student(int id, String name, String department, double gpa) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}