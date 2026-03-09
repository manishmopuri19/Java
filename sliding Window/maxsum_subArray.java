//Maximum Sum Subarray of Size K

import java.util.*;
public class maxsum_subArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        
        int k=sc.nextInt();

        int max_sum=Integer.MIN_VALUE;
        int val_sum=0;

        System.out.println(slidinggWindow(arr,k,max_sum,val_sum));
        
    }

    private static int slidinggWindow(int[] arr, int k, int max_sum, int val_sum) {
        
        for(int i=0;i<k;i++){
            val_sum+=arr[i];
            max_sum=val_sum;
        }

        for(int i=k;i<arr.length;i++){
            val_sum=val_sum-arr[i-k]+arr[i];
            max_sum=Math.max(val_sum,max_sum);
        }
        return  max_sum;
    }
}
