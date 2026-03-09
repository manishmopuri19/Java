package Cp;
import java.util.*;
public class ParanthesisCombination {
    static void backtracking(String str,int open,int close,List<String> lst,int n){
        if(open+close==2*n){
            lst.add(str);
            return ;
        }
        if(open<n){
            backtracking(str+"(", open+1, close, lst, n);
        }
        if(close<open){
            backtracking(str+")", open, close+1, lst, n);
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        List<String> lst=new ArrayList<>();
        backtracking("", 0, 0, lst, n);
        System.out.println(lst);

    }
}
