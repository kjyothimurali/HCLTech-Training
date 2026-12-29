
import java.util.*;

class Student implements Comparable<Student> {

    String name;
    int age;
    double gpa;

    Student(String name, int age, double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    // Sort by GPA in descending order
    @Override
    public int compareTo(Student s) {
        return Double.compare(s.gpa, this.gpa);
    }

    @Override
    public String toString() {
        return name + " | Age: " + age + " | GPA: " + gpa;
    }
}

// Comparator to sort by name
class NameComparatorS implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}

public class ComparingStudents {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 21, 8.5));
        students.add(new Student("Anjali", 20, 9.2));
        students.add(new Student("Kiran", 22, 7.8));
        students.add(new Student("Bharath", 21, 8.9));

        // Comparable: Sort by GPA descending
        Collections.sort(students);

        System.out.println("Sorted by GPA (Descending):");

        for (Student s : students) {
            System.out.println(s);
        }

        // Comparator: Sort by name ascending
        Collections.sort(students, new NameComparatorS());

        System.out.println("\nSorted by Name (Ascending):");

        for (Student s : students) {
            System.out.println(s);
        }
    }
}
