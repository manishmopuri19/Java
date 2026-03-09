import java.util.Scanner;
public class Square {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] mat=new int[n][n];
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat.length;j++){
                mat[i][j]=sc.nextInt();
            }
        }

        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat.length;j++){
                mat[i][j]=mat[i][j]*mat[i][j];
            }
        }
       for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat.length;j++){
              System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
}
}
