import java.util.function.*;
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
public class ConsumerEmployee {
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
        Consumer<Employee> e=(Employee emp)->System.out.println(emp.name);
        for(Employee emp:list){
        e.accept(emp);
        }
        sc.close();
    }
}
