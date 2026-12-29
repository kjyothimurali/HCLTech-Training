import java.util.*;
interface Validate{
    String check(int a);
}
public class EvenLambda{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int a=sc.nextInt();
        Validate ad=(int x)->{ return x%2==0?"Even":"Odd";};
        System.out.println(ad.check(a));
        sc.close();
    }
}

