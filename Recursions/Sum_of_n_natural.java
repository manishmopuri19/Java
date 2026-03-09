
import java.util.*;

public class Sum_of_n_natural {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=sum_of_num(n,0);
        System.out.println(sum);
    }

    private static int sum_of_num(int n,int sum) {
        if(n==0){
            return sum;
        }
        return sum_of_num(n-1, sum+n);
    }
}
