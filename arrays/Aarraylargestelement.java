package arrays;
import java.util.Scanner;
public class Aarraylargestelement {

    public static int largest(int[] arr){
       int max=arr[0];
       for(int i=1;i<arr.length;i++){
        if(max<arr[i]){
            max=arr[i];
        }
    }
    return max;
       }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of an array");
        int size=sc.nextInt();
        
        int[] arr=new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int num=largest(arr);
        System.out.println("the largest element of the array is ");
        System.out.println(num);
sc.close();
    }
}
