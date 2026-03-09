import java.util.*;
public class MergeSort {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);

       int n=sc.nextInt();

       int[] arr=new int[n];

       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       }
       arr=mergeSort(arr);

       System.out.println(Arrays.toString(arr));
    }
 
    static int[] mergeSort(int[] arr) {
        if(arr.length==1){
            return arr;
        }
        int mid=arr.length/2;

        int[] left=mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int[] right=mergeSort(Arrays.copyOfRange(arr, mid, arr.length));

        return merge(arr,left,right);
    }

    static int[] merge(int[] arr, int[] left, int[] right) {
        int i=0;
        int j=0;
        int ind=0;

        while(i<left.length && j<right.length){
            if(left[i]<right[j]){
                arr[ind++]=left[i];
                i++;
            }
            else{
                arr[ind++]=right[j];
                j++;
            }

           
        }
         while(i<left.length){
                arr[ind++]=left[i++];
            }
            while(j<right.length){
                arr[ind++]=right[j++];
            }
        return arr;
    
    }

    
}
