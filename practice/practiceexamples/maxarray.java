import java.util.Scanner;
import java.util.Arrays;
public class maxarray {
    public static void main(String[] args) {
       
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the elements into the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();

        }
        System.out.println(Arrays.toString(arr));
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
           if(max<arr[i]){
            max=arr[i];
           }
                
            }
            System.out.println("the maximum number in this array is" +max);
        
                
sc.close();

    }
}
