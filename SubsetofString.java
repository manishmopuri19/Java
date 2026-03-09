//Generate all subsets of a string
import java.util.*;
public class SubsetofString {
    static void subsetfinder(String s,int i,String curr,List<String> lst){
        if(i==s.length()){
            lst.add(curr);
            
            return;
        }
        
        subsetfinder(s,i+1,curr,lst);
        subsetfinder(s,i+1,curr+s.charAt(i),lst);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        
        List<String> lst=new ArrayList<>();

       subsetfinder(s,0,"",lst);
       System.out.println(lst);
    }
}
