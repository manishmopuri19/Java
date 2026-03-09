package DSA.Map;

import java.util.*;

public class NonRepeatingCharacterinString {
    public static void main(String[] args) {
        String str="hello worrrld";

        str=str.replace(" ", "");
        Map<Character,Integer> map=new HashMap<>();

        char[] arr=str.toCharArray();

        for(char c:arr){
            map.put(c,map.getOrDefault(c, 0)+1);
        }
        for(char c:arr){
           int i= map.get(c);
           if(i==1){
            System.out.println(c);
           }
        }

    }
}
