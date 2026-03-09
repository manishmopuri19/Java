
import java.util.*;

public class Binary_Search_Recursion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int key=sc.nextInt();
       int res_ind=BinarySearch(arr,0,n,key);

       System.out.println("key found at index --->"+res_ind);
    }

    private static int BinarySearch(int[] arr, int i, int j,int key) {
        if(i>j){
            return -1;
        }
        int mid=i+(j-i)/2;
        if(key==arr[mid]){
            return mid;
        }
        if(key>arr[mid]){
            return BinarySearch(arr, mid+1, j,key);
        }
        return BinarySearch(arr, i, mid-1, key);
    }
}
