package Cp;
import java.util.*;
public class LongestCommonSubsquence {

    static int LCS(int[][] dp,String a,String b,int i,int j){
        if(i<0||j<0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(a.charAt(i)==b.charAt(j)){
            dp[i][j]=1+LCS(dp, a, b, i-1, j-1);
        }
        else{
            dp[i][j]=Math.max(LCS(dp, a, b, i-1, j),LCS(dp, a, b, i, j-1));
        }
        return dp[i][j];
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String a=sc.nextLine();
        String b=sc.nextLine();

        int i=a.length();
        int j=b.length();

        int[][] dp=new int[i][j];

        for(int[] ar:dp){
            Arrays.fill(ar,-1);
        }

        System.out.println(LCS(dp,a,b,i-1,j-1));
    }
}
