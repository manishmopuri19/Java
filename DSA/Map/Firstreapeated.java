package DSA.Map;

import java.util.*;

public class Firstreapeated {
    public static void main(String[] args) {
        int[] arr={3,4,1};

        Map<Integer,Integer> map=new HashMap<>();

        for(int i:arr){
            if(map.containsKey(i)){
                System.out.println(i);
                
                break;
            }
            map.put(i,map.getOrDefault(i,0)+1);
        }
        
    }
}
