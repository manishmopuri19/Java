package SubArray;

import java.util.Scanner;

public class MaxSubArray {
    public static int Max_sum(int[] arr,int n){
        int max=0;
        int f_max=0;
        for(int i=0;i<arr.length;i++){
            max=0;
            for(int j=i;j<arr.length;j++){
                max+=arr[j];
                if(f_max>max){
                f_max=max;
            }
            }
        }
        return f_max;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int max=Max_sum(arr, n);
        System.out.println(max);
    }
}
