package Cp.DynamicProgramming;
import java.util.*;
public class Pathcount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();

        int[][] dp=new int[r][c];
        for(int i=0;i<r;i++){
            dp[i][0]=1;
        }

         for(int i=0;i<r;i++){
            dp[0][i]=1;
        }
        for(int i=0;i<r;i++){
            for(int j=1;j<c;j++){
                dp[i][j]=dp[i-1][j]+dp[i][j-1];
            }
        }
        System.out.println(dp[r-1][c-1]);
    }
}
