import java.util.HashMap;
import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class EmployeeDirectory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Employee> map = new HashMap<>();

        while (true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Display All Employees");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (map.containsKey(id)) {
                        System.out.println("Employee already exists");
                        break;
                    }

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter salary: ");
                    double salary = sc.nextDouble();

                    map.put(id, new Employee(id, name, salary));
                    System.out.println("Employee added successfully");
                    break;
                }

                case 2: {
                    System.out.print("Enter employee ID: ");
                    int id = sc.nextInt();

                    if (map.containsKey(id)) {
                        map.get(id).display();
                    } else {
                        System.out.println("Employee not found");
                    }
                    break;
                }

                case 3: {
                    System.out.print("Enter employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (map.containsKey(id)) {
                        System.out.print("Enter new name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter new salary: ");
                        double salary = sc.nextDouble();

                        map.put(id, new Employee(id, name, salary));
                        System.out.println("Employee updated successfully");
                    } else {
                        System.out.println("Employee not found");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Enter employee ID: ");
                    int id = sc.nextInt();

                    if (map.containsKey(id)) {
                        map.remove(id);
                        System.out.println("Employee deleted successfully");
                    } else {
                        System.out.println("Employee not found");
                    }
                    break;
                }

                case 5: {
                    if (map.isEmpty()) {
                        System.out.println("No employees found");
                    } else {
                        for (Employee e : map.values()) {
                            e.display();
                            System.out.println();
                        }
                    }
                    break;
                }

                case 6:
                    System.out.println("Program ended");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}