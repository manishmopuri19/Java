package arrays;
import java.util.Arrays;
import java.util.Scanner;
public class ArraysecondLargest2 {
    public static void secondLargest(int [] arr){
     
        int max=arr[0];
       
        
        for(int i=0;i<arr.length;i++){
         
        }
    } 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[] arr=new int[size];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        secondLargest(arr);
        sc.close();
    }
}
