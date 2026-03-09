import java.util.*;
public class BinarySearch{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();

       int ind= BinarySearchfun(arr,target,0,n-1);
       System.out.println("index "+ind);
    }

     static int BinarySearchfun(int[] arr,int target, int i, int j) {
        if(i>j){
            return -1; 
        }
        int mid=i+(j-i)/2;
        if(arr[mid]==target){
            return mid;
        }
        if(target<=arr[mid]){
            return BinarySearchfun(arr, target, i, mid-1);
        }
        return BinarySearchfun(arr, target, mid+1, j);
    }
}
