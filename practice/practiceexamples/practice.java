import java.util.Arrays;
import java.util.Scanner;
public class practice {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("enter the size of an array");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the elements into an array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
        
            if(arr[i]==2||arr[i]==3){
                int temp=arr[i];
                arr[i]=9;

            }
            
        }
    
        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}
