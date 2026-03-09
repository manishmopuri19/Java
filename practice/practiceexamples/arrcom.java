import java.util.Scanner;
import java.util.Arrays;
public class arrcom {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of an array");
        int size=sc.nextInt();
        int[][] arr=new int[size][size];

        System.out.println("enter the elements");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                arr[i][j]=sc.nextInt();
                
            }
            
        }
    
        System.out.println(Arrays.deepToString(arr));
        sc.close();
        
        }

    }       
    
    

