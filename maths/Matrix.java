package maths;
import java.util.Scanner;
public class Matrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the matrix");
        int size=sc.nextInt();
        int sum=0;
        int[][] mat=new int[size][size];
        int[][] res=new int[size][size];
        System.out.println("enter the number into the matrix ");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                mat[i][j]=sc.nextInt();
               res[i][j]=mat[i][j];
            }
        }
        for(int i=0;i<size;i++){
            sum=0;
            for(int j=0;j<size;j++){
                if(i==j){
                  if(i==0&&j==0){
                    sum=sum+(mat[i][j+1]+mat[i+1][j]+mat[i+1][j+1]);
                    mat[i][j]=sum;
                    
                }
                else if(i==size-1 && j==size-1){
                    sum=sum+(mat[i][j-1]+mat[i-1][j-1]+mat[i-1][j]);
                    mat[i][j]=sum;
                }
                else{
                    sum=sum+(mat[i][j+1]+mat[i][j-1]+mat[i+1][j]+mat[i-1][j]+mat[i-1][j-1]+mat[i-1][j+1]+mat[i+1][j-1]+mat[i+1][j+1]);
                    mat[i][j]=sum;
                }
            }
        }
        }
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(res[i][j]<10){
              System.out.print("0"+mat[i][j]+" ");
                }
                else{
                    System.out.print(mat[i][j]+" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
    
}
//left-1.5 inch
//remaing-1 inch
//12
