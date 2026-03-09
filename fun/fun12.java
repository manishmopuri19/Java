import java.util.Scanner;
public class fun12 {

   static int Gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();

        int[] arr=new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int result=arr[0];
        for(int i=1;i<arr.length;i++){
            result=Gcd(result, arr[i]);
        }
        System.out.println("Gcd is --"+result);
        sc.close();
    }
}
