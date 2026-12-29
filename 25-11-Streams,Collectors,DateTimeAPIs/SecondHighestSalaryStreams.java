import java.util.*;
class Employee{
    int eid;
    String ename;
    double salary;
      Employee(int eid,String ename,double salary){
        this.eid=eid;
        this.ename=ename;
        this.salary=salary;
    }
}

public class SecondHighestSalaryStreams {
    public static void main(String[] args){
        List<Employee> list = new ArrayList<>();

        list.add(new Employee(105, "Ram", 85));
        list.add(new Employee(102, "Sam", 92));
        list.add(new Employee(104, "Aman", 75));
        list.add(new Employee(101, "John", 88));
        list.add(new Employee(103, "David", 95));
        Optional<Employee> secondSal=list.stream().distinct().sorted(Comparator.comparingDouble((Employee e)->e.salary).reversed()).skip(1).findFirst();
        secondSal.ifPresent(e->{
            System.out.println("Employee name:"+e.ename);
            System.out.println("Second highest salary:"+e.salary);
        });
    }
}
