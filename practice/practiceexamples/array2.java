import java.util.Arrays;
import java.util.Scanner;
public class array2 {
    public static void main(String[] args) {
        int temp;
       // int n;
        int result=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of an array");
        int size=sc.nextInt();
        int[] arr=new int[size];

        System.out.println("enter the elements into an array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
       
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(arr[i]<arr[j]){
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;

                }

            }  
       }
       System.out.println(Arrays.toString(arr));
       for (int i=0;i<arr.length-1;i++) {
        //int temp2=arr[i];
        
       
           if(i == arr.length-1 ){
            result=result-arr[i];
           }
           else{
            result=result+arr[i];
           }
           System.out.println(result);
       }
        
       
       System.out.println(result);
sc.close(); 
    }
    
}
