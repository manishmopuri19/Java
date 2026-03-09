
import java.util.Arrays;
import java.util.Scanner;

public class selectionSort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        Selection(arr,n,0,0);
        System.out.println(Arrays.toString(arr));
    }

    static void Selection(int[] arr, int r,int c, int max) {
        if(r==0){
            return;
        }
        if(r>c){
            if(arr[c]>arr[max]){
                max=c;
                Selection(arr, r, c+1, max);
            }
            else{
                Selection(arr, r, c+1, max);
            }
        }
        else{
            int temp=arr[r-1];
            arr[r-1]=arr[max];
            arr[max]=temp;
            Selection(arr, r-1, 0, 0);
        }
    }
}
