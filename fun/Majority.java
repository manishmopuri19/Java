import java.util.*;
public class Majority {
    static int FindMajority(int arr[],int size){
        int majority=0;
        int count=0;
        int n=size/2;
        for(int i=0;i<arr.length;i++){
            count=0;
            for(int j=0;j<=n;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if(count>n){
                return count;
            }
        }
        return majority;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int majority=FindMajority( arr,size);
        System.out.println();
        System.out.println(majority);
        sc.close(); 
    }
}
