import java.util.Scanner;
public class even {
    public static void main(String[] args) {
        int res;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value");
        int a=sc.nextInt();
        while (a>0) {
            res=a%10;
            if(res%2==0){
                System.out.println(+res+" is a even number");
                a=a/10;
            }
           else{
            System.out.println(+res+" is a odd number");
            a=a/10;
           }
            
        }
        
        sc.close();
        
    }
    
}
