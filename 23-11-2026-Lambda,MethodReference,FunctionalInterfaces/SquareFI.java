import java.util.*;
interface Square{
    int square(int a);
}
public class SquareFI{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int a=sc.nextInt();
        Square ad=(int x)->x*x;
        System.out.println(ad.square(a));
        sc.close();
    }
}

