import java.util.*;
public class Arrays1{
    public static void main(String[] args){
         //Scanner sc=new Scanner(System.in);
        //int n=sc.nextInt();
        int[] arr={1,2,3,4,5};
        int[] arr2=Arrays.copyOf(arr,arr.length);
        System.out.println(Arrays.equals(arr, arr2));
        System.out.println(Arrays.binarySearch(arr, 3));

    }
}

