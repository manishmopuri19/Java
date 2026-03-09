
import java.util.Scanner;
public class matrixmultiplecation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of an matrix");
        int size=sc.nextInt();

        int[][] arr1=new int[size][size];
        int[][] arr2=new int[size][size];
        int[][] arr3=new int[size][size];
        
        System.out.println("enter the elements into matrix");

        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                 arr1[i][j]=sc.nextInt();
            }

        }
        System.out.println("enter the elements into matrix 2");

        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                 arr2[i][j]=sc.nextInt();
            }

        }

        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                for(int k=0;k<size;k++){
                    arr3[i][j]=arr3[i][j]+arr1[i][k]*arr2[k][j];
                }
            }
        }

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(arr3[i][j] + " ");
            }
            System.out.println();
        }

sc.close();
    }
}
