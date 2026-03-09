import java.util.*;
public class maximum_element {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int min=arr[0];
        int res=maximum(arr,min,0);
        System.out.println(res);

    }

    private static int maximum(int[] arr, int max,int st) {
        if(st==arr.length){
            return max;
        }
        if(max<arr[st]){
            max=arr[st];
        }
        return maximum(arr, max, st+1);
    }
    
}
