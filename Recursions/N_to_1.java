import java.util.*;

public class N_to_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        List<Integer> lst=new ArrayList<>();
        printNum(n,lst);
        System.out.println(lst);
    }

    private static void printNum(int n, List<Integer> lst) {
        if(n==0){
            return;
        }
        lst.add(n);
        printNum(n-1, lst);
    }
}
