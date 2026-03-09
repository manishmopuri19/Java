package logics;
import java.util.Scanner;
public class Odd_even {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int s=sc.nextInt();
        int e=sc.nextInt();
        int[] arr=new int[n];
        int sum=0;

        int index=0;
        for(int i=1;i<=n;i++){
            if(i%2==1){
                arr[index++]=i;
            }
        }

        for(int i=1;i<=n;i++){
            if(i%2==0){
                arr[index++]=i;
            }
        }
        for(int i=s-1;i<e;i++){
            sum+=arr[i];
        }
        System.out.println(sum);
    }
}
