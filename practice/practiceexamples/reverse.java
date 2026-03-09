import java.util.Scanner;
public class reverse {
    public static void main(String[] args) {
        int rev=0;
        int n;
        Scanner sc=new Scanner(System.in);
        
        for(int i=0;i<=10;i++){
            System.out.println("enter the number");
        int num=sc.nextInt();
        while ((num>0)) {
            n=num%10;
            num=num/10;
            rev=rev*10+n;            
        }
    
        System.out.println("The reverse of the number");
        System.out.println(rev);
        rev=0;
    }
    sc.close();
        
    }
}
