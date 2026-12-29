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
class NameComparator implements Comparator<Employee>{
    public int compare(Employee e1,Employee e2){
        return e1.name.compareTo(e2.name);
    }
}
class SalaryComparator implements Comparator<Employee>{
    public int compare(Employee e1,Employee e2){
        return Double.compare(e1.salary,e2.salary);
    }
}
public class ComparingEmployee {
    public static void main(String[] args){
        ArrayList<Employee> list=new ArrayList<>();
        list.add(new Employee(101,"Ram",10000));
        list.add(new Employee(104,"Sam",20000));
        list.add(new Employee(102,"Aman",5000));
        Collections.sort(list,new NameComparator());
        System.out.println("Employees sorted by name");
        for(Employee e:list){
            System.out.println("Id: "+e.id+"  Name:"+e.name+"   Salary:"+e.salary);
        }
        Collections.sort(list,new SalaryComparator());
        System.out.println("Employees sorted by salary");
        for(Employee e:list){
            System.out.println("Id: "+e.id+"  Name:"+e.name+"   Salary:"+e.salary);
        }
    }
}
