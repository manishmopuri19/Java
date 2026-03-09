package DSA.Map;

import java.util.HashMap;
import java.util.Map;

public class CountFrequency {
    public static void main(String[] args) {
    String str="java is love and love is java";

    String[] arr=str.split(" ");

    Map<String,Integer> map=new HashMap<>();

    for(String s:arr){
        map.put(s,map.getOrDefault(s, 0)+1 );
    }
    
         
    System.out.println(map);
    }
}
