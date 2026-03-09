import java.util.Scanner;
public class star {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int a=sc.nextInt();
        //System.out.println("enter the number");
        //int b=sc.nextInt();
        for(int i=0;i<=a;i++){
            for(int j=i;j<=a;j++){
                System.out.print( " ");
            }
            for (int j = i; j <= 2*i-1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}
