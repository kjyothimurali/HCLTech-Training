import java.util.function.*;
import java.util.*;
public class FunctionFI {
    public static void main(String[] args){
        List<String> list=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 5 strings: ");
        for(int i=0;i<5;i++){
            String s=sc.next();
            list.add(s);
        }
        Function<String,Integer> fun=str->str.length();
        for(String i:list){
            System.out.println("Length of String "+i+" is "+ fun.apply(i));
        }
        sc.close();
    }
}
