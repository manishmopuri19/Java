//hashmaping
import java.util.*;
public class fun11 {
    public static void main(String[] args) {
        HashMap<String,Integer> str=new HashMap<>();
        String sen="all all hi a a";
        String[] arr=sen.split("\\s");

        for (String word : arr) {
            if(str.containsKey(word)) str.put(word, str.get(word)+1);
            else
            str.put(word, 1);
        }

        System.out.println(str.keySet());
        for (String maps : str.keySet()) {
            System.out.println(maps +":"+str.get(maps));
        }
    }
}
