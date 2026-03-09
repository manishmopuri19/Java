
import java.util.Arrays;
import java.util.Scanner;
public class uniquesum {
    public static void main(String[] args) {
       int a;
       int res=0;
       Scanner sc=new Scanner(System.in);
       boolean[] arr=new boolean[10];
       System.out.println("enter the number");
       int num=sc.nextInt();
       System.out.println(Arrays.toString(arr));
      while(num>0){
        a=num%10;
        num=num/10;
        if(!arr[a]){
            res=res+a;
            arr[a]=true;
            System.out.println(Arrays.toString(arr));
        }
      }
      System.out.println(Arrays.toString(arr));
      System.out.println("after the unique elements sum the result id "+res);
        sc.close();
}
}
