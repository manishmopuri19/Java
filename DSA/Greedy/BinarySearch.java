package DSA.Greedy;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int tar=sc.nextInt();

        int[] arr=new int[n];


        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int i=0;
        int j=n-1;
        int ind=-1;
        while (i<=j) {
            int mid=(i+j)/2;

            if(arr[mid]==tar){
                ind=mid;
                break;
            }
            if(arr[mid]>tar){
                j=mid-1;
            }
            else{
                i=mid+1;
            }
            
        }
        System.out.println(ind);
    }
}
