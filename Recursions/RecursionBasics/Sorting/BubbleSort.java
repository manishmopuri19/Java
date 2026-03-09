import java.util.*;
public class BubbleSort{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        Bubble(arr,n-1,0);
        System.out.println(Arrays.toString(arr));
    }

   static void Bubble(int[] arr, int n,int s) {
        if(n==0){
            return;
        }
        if(n>s){
            if(arr[s]>arr[s+1]){
                int temp=arr[s];
                arr[s]=arr[s+1];
                arr[s+1]=temp;
            }
                Bubble(arr, n, s+1);
        }
        else{
            Bubble(arr, n-1, 0);
        }
    }
}