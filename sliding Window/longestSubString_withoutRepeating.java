import java.util.*;
public class longestSubString_withoutRepeating {
     public static int MaxLengthOfSubString(String str,int n){
        int left=0;
        int max=0;

        Set<Character> set=new HashSet<>();
        int start=0;
        for(int right=0;right<n;right++){

            while(set.contains(str.charAt(right))){
                set.remove(str.charAt(left));
                left++;
            }
            set.add(str.charAt(right));
            max=Math.max(max,right-left+1);
            start=left;
        }
        
        System.out.println(str.substring(start,max));
        return max;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        String str="abcabcda";
        
        int max_length=MaxLengthOfSubString(str,str.length());
        System.out.println(max_length);
    }


   
}
