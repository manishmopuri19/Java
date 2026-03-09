import java.util.*;
public class Sorted_arr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        boolean is_sorted=Sort_find(arr,1);
        System.out.println(is_sorted);
    }

    private static boolean Sort_find(int[] arr, int i) {
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return Sort_find(arr, i+1);
    }
    
}
