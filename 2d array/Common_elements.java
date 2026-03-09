import java.util.Scanner;

public class Common_elements {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

       int n= sc.nextInt();
       int[][] mat1=new int[n][n];
       int[][] mat2=new int[n][n];

       for(int i=0;i<mat1.length;i++){
        for(int j=0;j<mat1.length;j++){
            mat1[i][j]=sc.nextInt();
        }
       }
       for(int i=0;i<mat1.length;i++){
        for(int j=0;j<mat1.length;j++){
           System.out.print(mat1[i][j]+" ");
        }
        System.out.println();
       }

       for(int i=0;i<mat2.length;i++){
        for(int j=0;j<mat2.length;j++){
            mat2[i][j]=sc.nextInt();
        }
       }
       for(int i=0;i<mat1.length;i++){
        for(int j=0;j<mat1.length;j++){
           System.out.print(mat2[i][j]+" ");
        }
        System.out.println();
       }


       System.out.println("-----------------------------------");
       for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            
            for(int k=0;k<n;k++){
                for(int l=0;l<n;l++){
                    if(mat1[i][j]==mat2[k][l]){
                        System.out.print(mat1[i][j]+" ");
                        mat2[k][l]=Integer.MIN_VALUE;
                    }
                }
            }
        }
       }
    }
}
