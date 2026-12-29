import java.util.Scanner;

public class LambdaExp {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        Runnable r1=()->{
                System.out.println("Addition: "+(a+b));
            };
        Runnable r2=()-> {
                System.out.println("Subtraction:"+(a-b));
            };
        Runnable r3=()-> {
                System.out.println("Multiplication:"+(a*b));
            };
        Thread t1=new Thread(r1);
        Thread t2=new Thread(r2);
        Thread t3=new Thread(r3);
        t1.start();
        t2.start();
        t3.start();
        sc.close();
    }
}
