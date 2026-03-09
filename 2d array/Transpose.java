import java.util.Scanner;
public class Transpose {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=3;
        int[][] mat=new int[n][n];
        int[][] mat2=new int[n][n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                mat[i][j]=sc.nextInt();
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
               mat2[j][i]=mat[i][j];
            }
        }

          for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
              System.out.print(mat2[i][j]+" ");
            }
            System.out.println();
        }

        
    }
}
