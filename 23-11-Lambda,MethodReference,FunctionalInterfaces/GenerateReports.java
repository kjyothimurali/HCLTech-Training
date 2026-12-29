
import java.util.*;
import java.io.*;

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

public class GenerateReports {

    static void saveReport(List<Student> list, String filename) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {

            bw.write("========== STUDENT REPORT ==========");
            bw.newLine();

            bw.write(String.format("%-10s %-15s %-10s",
                    "ID", "NAME", "MARKS"));
            bw.newLine();

            bw.write("------------------------------------");
            bw.newLine();

            for (Student s : list) {
                bw.write(String.format("%-10d %-15s %-10.2f",
                        s.id, s.name, s.marks));
                bw.newLine();
            }

            System.out.println(filename + " generated successfully!");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();

        list.add(new Student(105, "Ram", 85));
        list.add(new Student(102, "Sam", 92));
        list.add(new Student(104, "Aman", 75));
        list.add(new Student(101, "John", 88));
        list.add(new Student(103, "David", 95));

        // Report based on ID
        list.sort((s1, s2) -> Integer.compare(s1.id, s2.id));
        saveReport(list, "Student_ID_Report.txt");

        // Report based on Name
        list.sort((s1, s2) -> s1.name.compareToIgnoreCase(s2.name));
        saveReport(list, "Student_Name_Report.txt");

        // Report based on Marks
        list.sort((s1, s2) -> Double.compare(s2.marks, s1.marks));
        saveReport(list, "Student_Marks_Report.txt");

    }
}
