import java.util.*;
class Employee{
    int id;
    String name;
    double salary;
    Employee(int id,String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
}
class EmployeeSort{
    public static int compare(Employee e1,Employee e2){
        return e1.name.compareTo(e2.name);
    }
}

public class SortByName {
    public static void main(String[] args){
        List<Employee> list=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<5;i++){
            System.out.println("Enter id,name,salary of each employee:");
            String[] input=sc.nextLine().split("\s+");
            int id=Integer.parseInt(input[0]);
            String name=input[1];
            double salary=Double.parseDouble(input[2]);
            list.add(new Employee(id,name,salary));
            System.out.println("Employee added successfully!");
        }
        Comparator<Employee> CompareWithSalary=EmployeeSort::compare;
        Collections.sort(list,CompareWithSalary);
        System.out.println("Employees sorted by name");
        for(Employee e:list){
            System.out.println("EmpId: "+e.id+" Name: "+e.name+" Salary: "+e.salary);
        }
        sc.close();
    }
} 
