import java.util.Arrays;
import java.util.Scanner;
public class method2 {
   
    public static void main(String[] args) {
       
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size =sc.nextInt();
        String[] arr=new String[size];
        System.out.println("enter the elements in java");
        for(int i=0;i<=size;i++){
         arr[i]=sc.nextLine();
        }
        System.out.println(Arrays.toString(arr));
       sc.close();
    }
}