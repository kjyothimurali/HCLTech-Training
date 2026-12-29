
import java.util.*;
import java.util.stream.*;
import java.util.function.*;
import java.util.Map;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    @Override 
    public String toString(){
        return "ID: "+id+" Name: "+name+" Department: "+department+" Salary: "+salary;
    }
}

public class EmployeeGrouping {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Arun", "IT", 50000),
            new Employee(2, "Bala", "HR", 35000),
            new Employee(3, "Charan", "IT", 60000),
            new Employee(4, "Divya", "Finance", 45000),
            new Employee(5, "Esha", "HR", 40000),
            new Employee(6, "Farhan", "IT", 55000),
            new Employee(7, "Gita", "Finance", 50000),
            new Employee(8, "Hari", "Sales", 30000)
        );

        Map<String, Long> result = employees.stream()
            .collect(Collectors.groupingBy(
                e -> e.department,
                Collectors.counting()
            ));

        result.forEach((department, count) ->
            System.out.println(department + " : " + count)
        );
        employees.stream().filter(e->e.salary>50000).forEach(System.out::println);
    }
}
