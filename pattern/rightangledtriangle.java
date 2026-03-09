package pattern;
import java.util.Scanner;

class manish{
    int n;
    manish(int n){
        n=n;
    }
    void tri(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
public class rightangledtriangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        manish m=new manish(n);

sc.close();
    }
}
