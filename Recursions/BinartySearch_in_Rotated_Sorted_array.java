import java.util.*;
public class BinartySearch_in_Rotated_Sorted_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        int ind=search(arr,target,0,n-1);
        System.out.println(ind);
    }

    private static int search(int[] arr,int target, int i, int j) {
        if(i>j){
            return -1;
        }
        int mid=i+(j-i)/2;
        if(arr[mid]==target){
            return mid;
        }
        
        if(arr[i]<=arr[mid]){
        if(target<=arr[mid] && target>=arr[i]){
            return search(arr, target, i, mid-1);
        }
        else{
            return search(arr, target, mid+1, j);
        }
    }
    if(target>=arr[mid+1] && target<=arr[j]){
        return search(arr, target, mid+1, j);
    }
    return search(arr, target, i, mid-1);
    }
}
