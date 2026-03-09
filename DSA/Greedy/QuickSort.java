package DSA.Greedy;

import java.util.Scanner;

public class QuickSort {
    static void quick(int[] arr,int low,int high){
        if(low>=high){
            return ;
        }
        int pivot=sort(arr,low,high);
        quick(arr, low,pivot-1);
        quick(arr, pivot+1, high);
    }

    static int sort(int[] arr,int low,int high){
        int pivot=arr[high];
        int i=low-1;

        for(int j=low;j<high;j++){
            if(arr[j]<pivot){
                i++;
                swap(arr,i,j);
            }
        }
        swap(arr, i+1, high);

        return i+1;
    }

    static void swap(int[] arr,int a,int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        quick(arr,0,n-1);

        for(int a:arr){
            System.out.println(a+" ");
        }
    }
}
