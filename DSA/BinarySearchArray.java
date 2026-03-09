package DSA;
import java.util.Scanner;
public class BinarySearchArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int tar=sc.nextInt();
        int left=0;
        int right=n-1;
        int ind=-1;
        int mid=0;
        while(left<=right){
            mid=(left+right)/2;
            if(arr[mid]==tar){
                ind=mid;
                break;
            }
            
            else if(arr[left]<tar){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        System.out.println(ind);
    }
}
