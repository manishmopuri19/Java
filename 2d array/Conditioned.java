import java.util.Scanner;
public class Conditioned {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=3;
        int [][] mat1=new int[n][n];
          int [][] mat2=new int[n][n];

          for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                mat1[i][j]=sc.nextInt();
            }
          }

          System.out.println("enter the second array");

          for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                mat2[i][j]=sc.nextInt();
            }
          }
          for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
              if(mat1[i][j]==mat2[i][j]){
                mat1[i][j]=1;
              }
              else{
               mat1[i][j]=0;
              }
            }
          }
          for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(mat1[i][j]+" ");
            }
            System.out.println();
          }

    }
}
