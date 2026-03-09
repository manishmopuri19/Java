import java.util.*;
public class power_of_a_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int num=sc.nextInt();
        int pow=sc.nextInt();
        int res=0;
        res=Power(num,pow);
        

        System.out.println((double)res);


    }

    private static int Power(int num, int pow) {
        if(pow==0){
            return 1;
        }
        if (pow < 0) {
            return 1 / Power(num, -pow);
        }
        
        return num*Power(num, pow-1);
    }

    
}
