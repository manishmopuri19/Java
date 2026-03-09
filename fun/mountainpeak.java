import java.util.*;
public class mountainpeak {
    static int findpeak(int[] arr,int size){
        int peak=0;
        for(int i=1;i<arr.length-1;i++){
            if(arr[i]>arr[i-1] && arr[i]>arr[i+1]) peak=Math.max(arr[i],peak);
            else continue;
        }

        return peak;
        
    }
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();

        int[] arr=new int[size];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        int peak=findpeak(arr,size);
        System.out.println(peak);
        sc.close();

    }
}