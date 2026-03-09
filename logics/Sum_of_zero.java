package logics;
import java.util.Scanner;
public class Sum_of_zero {
    public static void main(String[] args) {
        //Scanner sc=new Scanner(System.in);
        int size=6;
       // int[] arr=new int[size];
       int[] arr={1,1,-2,0,-1,1};

       for(int i=0;i<arr.length;i++){
        for(int j=i+1;j<arr.length;j++){
            if(j==i){
                continue;
            }
            for(int k=j+1;k<arr.length;k++){
                if(k==i || k==j){
                    continue;
                }
                else if(arr[i]+arr[j]+arr[k]==0){
                    System.out.println("the set are "+i+" "+j+" "+k);

                }

                
            }
        }
       }
        

    }
}
