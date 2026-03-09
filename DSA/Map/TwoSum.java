package DSA.Map;
import java.util.*;
public class TwoSum {
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5};
        int target=9;

        Map<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int val=target-nums[i];
            if(map.containsKey(val)){
                System.out.println(nums[i]+" "+val+" and there indexes are "+map.get(val)+" "+i);
                break;
            }
            map.put(nums[i],i);

        }
    }
}
