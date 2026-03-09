package maths;
import java.util.Scanner;
public class MiddleElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
       int num=sc.nextInt();
       int count=0;
       int a;
       int y=num;
       int b=1;
       a=num%10;

           while(num>0){
            num=num/10;
            count++;
           }
        count=count-1;
        for(int i=1;i<=count;i++){
            b=b*10;
        }
        y=y/b;
        System.out.println(a+y);

        sc.close();

    }
}
