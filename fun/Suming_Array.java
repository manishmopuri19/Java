import java.util.*;
public class Suming_Array {
    public static int[] Summing(int[] arr,int size){
        int sum=0;

        for(int i=0;i<arr.length;i++){
            sum=sum*10+arr[i];
        }
        sum+=1;
        int val=sum;
        int len=0;
        while (sum!=0) {
            len++;
            sum/=10;
        }
        int[] res=new int[len];
        while (val!=0) {
            for(int i=len-1;i>=0;i--){
                res[i]=val%10;
                val/=10;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       
        int size=sc.nextInt();
         int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int[] res=Summing(arr, size);
        System.out.println(Arrays.toString(res));
        sc.close();
    }
}
