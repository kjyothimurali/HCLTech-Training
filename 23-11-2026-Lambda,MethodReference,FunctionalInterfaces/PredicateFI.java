import java.util.function.*;
import java.util.*;

public class PredicateFI {
    public static void main(String[] args){
        List<Integer> list=Arrays.asList(10,53,22,67,29,573,443,21,24);
        Predicate<Integer> gt50=n->n>50;
        for(Integer i:list){
            System.out.println(i+" is greater than 50 "+ gt50.test(i));
        }
    }
}
