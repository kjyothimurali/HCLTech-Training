import java.util.*;
interface Addition{
    void add(int a,int b);
}
class AddLambda{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 2 numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        Addition ad=(int x,int y)->{ System.out.println("Sum of "+a+ " and "+b+" is "+(a+b));};
        ad.add(a,b);
        sc.close();
    }
}