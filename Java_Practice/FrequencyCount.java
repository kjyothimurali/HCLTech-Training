import java.util.*;
public class FrequencyCount {
    public static void main(String[] args){
        List<String> list=new ArrayList<>(Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple"));
        Map<String, Integer> frequencyMap=new HashMap<>();
        for(String fruit:list){
            frequencyMap.put(fruit, frequencyMap.getOrDefault(fruit, 0)+1);
        }
        for(Map.Entry<String, Integer> entry:frequencyMap.entrySet()){
            System.out.println(entry.getKey()+" : "+entry.getValue());
        }
    }
}
