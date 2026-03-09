package practice.practiceexamples;
import java.util.*;
public class MatrixZigzag {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int[][] mat=new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                mat[i][j]=sc.nextInt();
            }
        }

    //zigzag pattern
    for(int i=0;i<m;i++){
        if (i%2==0) {
            for(int j=0;j<n;j++){
                System.out.println(mat[i][j]);
            }
        }
        else{
            for(int j=n-1;j>=0;j--){
                System.out.println(mat[i][j]);
            }
        }
    }
}
}
