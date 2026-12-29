import java.util.function.*;
import java.util.*;
public class SupplierGenerateFI {
    public static void main(String[] args){
        System.out.println("Generate a random number:");
        Supplier<Double> s=()->Math.random();
        System.out.println("Random number generated: "+s.get());
        System.out.println("Generate an otp of 4 digit:");
        Random random=new Random();
        Supplier<Integer> sotp=()->random.nextInt(9000)+1000;
        System.out.println("Random otp generated: "+sotp.get());
    }
}
