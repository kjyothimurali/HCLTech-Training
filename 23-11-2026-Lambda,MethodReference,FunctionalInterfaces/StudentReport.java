import java.util.*;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

public class StudentReport {

    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();

        list.add(new Student(105, "Ram", 85));
        list.add(new Student(102, "Sam", 92));
        list.add(new Student(104, "Aman", 75));
        list.add(new Student(101, "John", 88));
        list.add(new Student(103, "David", 95));

        // Default sorting based on ID
        list.sort((s1, s2) -> Integer.compare(s1.id, s2.id));

        System.out.println("===== STUDENT REPORT BASED ON ID =====");
        printReport(list);

        // Sorting based on Name
        list.sort((s1, s2) -> s1.name.compareToIgnoreCase(s2.name));

        System.out.println("\n===== STUDENT REPORT BASED ON NAME =====");
        printReport(list);

        // Sorting based on Marks
        list.sort((s1, s2) -> Double.compare(s1.marks, s2.marks));

        System.out.println("\n===== STUDENT REPORT BASED ON MARKS =====");
        printReport(list);
    }

    static void printReport(List<Student> list) {

        System.out.printf("%-10s %-15s %-10s%n", "ID", "NAME", "MARKS");
        System.out.println("------------------------------------");

        for (Student s : list) {
            System.out.printf("%-10d %-15s %-10.2f%n",
                    s.id, s.name, s.marks);
        }
    }
}
