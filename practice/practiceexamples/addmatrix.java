import java.util.Scanner;
public class addmatrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        int[][] arr1=new int[size][size];
        int[][] arr2=new int[size][size];
        int[][] arr3=new int[size][size];
        
        System.out.println("enter the elements into a first matrix");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                 arr1[i][j]=sc.nextInt();
            }
        }
        System.out.println("enter the elements into a second matrix");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                 arr2[i][j]=sc.nextInt();
            }
        }

        System.out.println("the output of first matrix is");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                System.out.print(arr1[i][j]+" ");
            }System.out.println();
        }
        System.out.println("the output of second matrix is");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                System.out.print(arr2[i][j]+" ");
            }System.out.println();
        }

        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                arr3[i][j]=arr1[i][j]+arr2[i][j];
            }

        }

        System.out.println("the output matrix after adding is");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                System.out.print(arr3[i][j]+" ");
            }System.out.println();
        }
sc.close();
    }
}
