import java.util.Scanner;
public class event {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=0;
        int result=0;
        int sum1=0;
        int sum2=0;
        System.out.println("enter the number");
        int num=sc.nextInt();

        while(num>0){
             sum1=sum1+num%10;
            n=num%10;
            num=num/10;
            
            result =result*10+n;
            sum2=sum2+result%10;

            
        }
        System.out.println(result);
        System.out.println(sum1);
        System.out.println(sum2);
      /* if(sum1==sum2){
            System.out.println("the given numbers are equal");
        }
        else{
            System.out.println("the given number is not equal");
        } */ 
       System.out.println(sum1==sum2);
        
      sc.close();
    }
}
