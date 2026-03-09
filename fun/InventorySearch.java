import java.util.*;
public class InventorySearch {

    public static int[] Search(int[] arr,int target){
        int[] result={-1,-1};
        int i=0;
        int j=arr.length-1;
        while(i<=j){
            if(arr[i]==target && result[0]==-1){
                result[0]=i;
            }
            if(arr[j]==target && j>=i && result[1]==-1){
                result[1]=j;
            }
            i++;
            j--;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        int[] result=Search(arr, target);
        System.out.println(Arrays.toString(result));
        sc.close();
    }
}
