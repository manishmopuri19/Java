package Cp;

import java.util.*;
public class MinCostandMaxCost {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();

        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int i=0,j=n-1;
        int max=0,min=0;
        while(i<=j){
            min+=arr[i++];
            //i++;
            j-=k;
        }
        i=0;
        j=n-1;
         while(i<=j){
            max+=arr[j--];
            i+=k;
            // j--;
        }
        System.out.print(min+" "+max);
    }
}
