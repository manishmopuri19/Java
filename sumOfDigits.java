import java.util.Scanner;
public class sumOfDigits {

    static int SumOfDigits(int num){
        if(num==0){
            return 0;
        }
        return 0+num%10+SumOfDigits(num/10);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int num=sc.nextInt();

        int result=SumOfDigits(num);
        System.out.println(result);
    }
}
