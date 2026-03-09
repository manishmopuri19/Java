import java.util.Arrays;
import java.util.Scanner;
public class fun13 {
    static int find(int[] arr,int n){
        int result=0;
        Arrays.sort(arr);
       for(int i=0;i<arr.length;i++){
        if(i==0){
            if(arr.length==1) return arr[i];
            else if(arr[i]!=arr[i+1]) return arr[i];
            else continue;
            
        }

        else if(i==arr.length-1){
            if(arr[i]!=arr[i-1]) return arr[i];
            else continue;
            
        }
        else if(i>0 && i<arr.length-1){
            if(arr[i]!=arr[i+1] && arr[i]!=arr[i-1]) return arr[i];
            else continue;
        }
        
       }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int result=find(arr,size);
        System.out.print("the unique element is----");
        System.out.println(result);
        sc.close();
    }
}
