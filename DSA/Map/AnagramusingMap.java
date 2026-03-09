package DSA.Map;

import java.util.HashMap;
import java.util.Map;

public class AnagramusingMap {
    public static void main(String[] args) {
        String str1="ate";
        String str2="ettat";

        Map<Character,Integer>map1=new HashMap<>();
        Map<Character,Integer>map2=new HashMap<>();

        char[] arr1=str1.toCharArray();
        char[] arr2=str2.toCharArray();

        for (char c : arr1) {
            map1.put(c,map1.getOrDefault(c, 0)+1);
        }

        for(char c: arr2){
            map2.put(c,map2.getOrDefault(c,0)+1);
        }

        boolean is_anagram=true;

        for (char c : arr1) {
            if(map1.get(c)!=map2.get(c)){
                is_anagram=false;
            }
        }
        System.out.println(is_anagram ? "is anagram ":"not anagram");
    }
}
