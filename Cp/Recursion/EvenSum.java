package Cp.Recursion;
import java.util.Scanner;

public class EvenSum {
    static int Sum(int num,int E_sum,int o_sum){

        if(num==0)
        return 0;

        if((num%10)%2==0){
        E_sum=num%10;
            return Sum(num/10,E_sum,o_sum);
        }
        else{
            o_sum=num%10;
        return Sum(num/10,E_sum,o_sum);

        }
        
     }

     public static void main(String[] args) {
        ReverseWord re=new ReverseWord();
        re.
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int E_sum=0;
        int o_sum=0;
        int val=Sum(num,E_sum,o_sum);

        System.out.println(val);
    }
}
