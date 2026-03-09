//Check if array is sorted
import java.util.*;
public class sortedArrayCheck{
    static boolean Check(int[] arr,int i){
        if(i==arr.length){
            return true;
        }
        if(i!=0 && arr[i]<arr[i-1]){
            return false;
        }
        return Check(arr, i+1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
       boolean is_sorted=Check(arr,0);
       System.out.println(is_sorted);
    }
}
