package Cp;

import java.util.*;
public class PhoneKeypadCombination {
    static String key[]={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};

    static void backtrack(String s,int ind,List<String> lst,StringBuilder str){

        if(ind==s.length()){
            lst.add(str.toString());

            return;
        }
        String curr=key[s.charAt(ind)-'0'];

        for(char c:curr.toCharArray()){
            str.append(c);
            backtrack(s, ind+1, lst, str);
            str.deleteCharAt(str.length()-1);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        List<String> lst=new ArrayList<>();
        backtrack(s, 0, lst, new StringBuilder());
        System.out.println(lst);

    }
}
