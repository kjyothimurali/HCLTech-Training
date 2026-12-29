import java.io.*;
import java.util.*;

record Student(
    int id,
    String name,
    double marks1,
    double marks2,
    double marks3
) {
    double total() {
        return marks1 + marks2 + marks3;
    }
    double average() {
        return total() / 3;
    }
    String grade() {
        double avg = average();

        if (avg >= 90)
            return "A+";
        else if (avg >= 80)
            return "A";
        else if (avg >= 70)
            return "B";
        else if (avg >= 60)
            return "C";
        else if (avg >= 50)
            return "D";
        else
            return "Fail";
    }
}
public class StudentReportUsingRecords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Student " + (i + 1) + " Details:");
            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Marks 1: ");
            double m1 = sc.nextDouble();
            System.out.print("Marks 2: ");
            double m2 = sc.nextDouble();
            System.out.print("Marks 3: ");
            double m3 = sc.nextDouble();
            students.add(new Student(id, name, m1, m2, m3));
        }
        System.out.println("\n---------------- STUDENT REPORT ----------------");
        System.out.printf(
            "%-5s %-15s %-8s %-8s %-8s %-8s %-10s %-8s%n",
            "ID", "NAME", "MARK1", "MARK2", "MARK3",
            "TOTAL", "AVERAGE", "GRADE"
        );
        System.out.println("--------------------------------------------------------------------------");
        for (Student s : students) {
            System.out.printf(
                "%-5d %-15s %-8.2f %-8.2f %-8.2f %-8.2f %-10.2f %-8s%n",
                s.id(),
                s.name(),
                s.marks1(),
                s.marks2(),
                s.marks3(),
                s.total(),
                s.average(),
                s.grade()
            );
        }
        try (PrintWriter pw = new PrintWriter(
                new FileWriter("StudentReport.txt"))) {
            pw.printf( "%-5s %-15s %-8s %-8s %-8s %-8s %-10s %-8s%n", "ID", "NAME", "MARK1", "MARK2", "MARK3", "TOTAL", "AVERAGE", "GRADE" );
            pw.println("--------------------------------------------------------------------------");
            for (Student s : students) {
                pw.printf(
                    "%-5d %-15s %-8.2f %-8.2f %-8.2f %-8.2f %-10.2f %-8s%n",
                    s.id(),
                    s.name(),
                    s.marks1(),
                    s.marks2(),
                    s.marks3(),
                    s.total(),
                    s.average(),
                    s.grade()
                );
            }
            System.out.println("\nStudent details successfully written to file!");
        } catch (IOException e) {
            System.out.println("File writing error: " + e.getMessage());
        }
        sc.close();
    }
}