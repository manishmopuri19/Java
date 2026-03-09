import java.util.Scanner;
import java.util.Arrays;
public class arrayoperatios{
    static void manish1(int arr[]){
        int temp;
        boolean sorting;
        for(int i=0;i<arr.length;i++){
            sorting=false;
        for(int j=i+1;j<arr.length;j++){
            if(arr[i]>arr[j]){
                temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                sorting=true;
                
            }

        }
        if(!sorting) break;
    }

    }
}
  class arrayoperations{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("enter the numbers into the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();

        }
        System.out.println(Arrays.toString(arr));

        arrayoperatios.manish1(arr);
        
        System.out.println("after sorting");
        System.out.println(Arrays.toString(arr));
        
        
sc.close();
    }
}
