import java.util.Scanner;

abstract class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}

class FullTimeEmployee extends Employee {
    double monthlySalary;

    FullTimeEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    PartTimeEmployee(String name, int hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter full-time employee name: ");
        String name1 = sc.nextLine();

        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter part-time employee name: ");
        String name2 = sc.nextLine();

        System.out.print("Enter hours worked: ");
        int hours = sc.nextInt();

        System.out.print("Enter hourly rate: ");
        double rate = sc.nextDouble();

        Employee emp1 = new FullTimeEmployee(name1, salary);
        Employee emp2 = new PartTimeEmployee(name2, hours, rate);

        System.out.println("\nFull-Time Employee Details:");
        emp1.displayDetails();

        System.out.println("\nPart-Time Employee Details:");
        emp2.displayDetails();

        sc.close();
    }
}