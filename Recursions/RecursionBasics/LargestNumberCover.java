import java.util.*;
public class LargestNumberCover {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int [] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        int max=0;
        for(int i=0;i<arr.length;i++){

            max=arr[i];
            arr[i]=-1;

            for(int j=i;j>=0;j--){
               if(arr[j]<max){
                arr[j]=max;
               }
            }
        }
        arr[n-1]=-1;

        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }
    }

}
