import java.util.Scanner;
public class yappattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int o=1;
        System.out.println("enter the number");
        int n=sc.nextInt();

        for(int i=n;i>0;i--){
            for(int j=i;j<n;j++){
            System.out.print(o+ " ");
            o++;
        }
        System.out.println();

     }
    }
}
