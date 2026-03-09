import java.util.*;
public class numbers {
    public static void printNum(int s,int n,List lst){
        if(s==n){
            lst.add(s);
            return;
        }
        lst.add(s);
        printNum(s+1, n, lst);
        
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        List<Integer> lst=new ArrayList<>();

        printNum(0,n,lst);
        System.out.println(lst);
    }
}
