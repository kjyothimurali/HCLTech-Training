import java.util.Scanner;

public class Student {
    int rollNo;
    String name;
    double marks;

    Student() {
        rollNo = 0;
        name = "";
        marks = 0;
    }

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    double calculatePercentage() {
        return (marks / 500) * 100;
    }

    double calculatePercentage(int totalMarks) {
        return (marks / totalMarks) * 100;
    }

    char assignGrade() {
        return assignGrade(calculatePercentage());
    }

    char assignGrade(double percentage) {
        if (percentage >= 90)
            return 'A';
        else if (percentage >= 80)
            return 'B';
        else if (percentage >= 70)
            return 'C';
        else if (percentage >= 60)
            return 'D';
        else
            return 'F';
    }

    void display() {
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Percentage: " + calculatePercentage() + "%");
        System.out.println("Grade: " + assignGrade());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter roll number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter marks out of 500: ");
        double marks = sc.nextDouble();

        Student s = new Student(rollNo, name, marks);
        s.display();

        sc.close();
    }
}