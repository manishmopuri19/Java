package arrays;
import java.util.Scanner;
public class Arraysecondlargest {
    public static int SecondNumber(int[] arr){
        int max=arr[0];
        int max2=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max2=max;
                max=arr[i];
            }
            else if(max2<arr[i]&&arr[i]<max){
                max2=arr[i];
            }
        }
        return max2;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of an array");
        int size=sc.nextInt();

        int[] arr=new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int secondnum=SecondNumber(arr);
        
        System.out.println("the second largest number is ");
        System.out.println(secondnum);
        sc.close();
    }
}
