package Akash;

import java.util.*;


public class Main {
    public static void main(String[] args) {
  String str="swiss";

   Map<Character,Integer> map=new HashMap<>();

  for(int i=0;i<str.length();i++){
    // if(map.containsKey(str.charAt(i))){
    //     map.put(str.charAt(i),map.get(str.charAt(i))+1);
    // }
    map.put(str.charAt(i),map.getOrDefault(str.charAt(i), 0)+1);
  }
  char[] arr=str.toCharArray();
  for(char c:arr){
    if(map.get(c)==1){
        System.out.println(c);
        break;
    }
  }
    }
}
