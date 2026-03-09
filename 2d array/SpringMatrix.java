import java.util.Scanner;
public class SpringMatrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int[][] arr=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int row_start=0;
        int row_end=m-1;
        int col_start=0;
        int col_end=n-1;

        System.out.println("output");
        while (row_start<=row_end && col_start<=col_end) {
             
        for(int i=col_start;i<=col_end;i++){
            System.out.println(arr[row_start][i]+" ");
        }
        for(int i=row_start+1;i<=row_end;i++){
            System.out.println(arr[i][col_end]+" ");
        }
        
        if(row_start<row_end){
        for(int i=col_end-1;i>col_start-1;i--){
            System.out.println(arr[row_end][i]+" ");
        }
    }
    if(col_start<col_end){
        for(int i=row_end-1;i>row_start;i--){
            System.out.println(arr[i][col_start]+" ");
        }
    }
        row_start++;
        row_end--;
        col_start++;
        col_end--;
    }
     sc.close();
    }
}

