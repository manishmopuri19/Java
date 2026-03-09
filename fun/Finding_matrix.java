import java.util.*;
public class Finding_matrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int col=sc.nextInt();
        int row=sc.nextInt();
        int[][] mat=new int[col][row];
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                mat[i][j]=sc.nextInt();
            }
        }
        int size=col*row;
        int[] arr=new int[size];
        
        sc.close();
    }
}
