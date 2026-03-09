package DSA.Map;
import java.util.*;
public class LogestSubStringWithoutReapeating {
    public static void main(String[] args) {

        String str="abbabccd";
        Map<Character,Integer> map=new HashMap<>();

        char[] arr=str.toCharArray();
       
        String ss="";
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                System.out.println(ss);
                ss="";
                map.clear();

            }
            map.put(arr[i],i);
            ss+=arr[i];
        }
      


    }
}
