import java.util.*;
public class sumOfTheValuesInArray {
    
    static int SumArray(int[] arr,int n,int i){
        
        if(i==n){
            return 0;
        }

        return 0+arr[i]+SumArray(arr, n, i+1);
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

       int result=SumArray(arr,n,0);
       System.out.println("sum of the values are:- "+result);
    }
}
