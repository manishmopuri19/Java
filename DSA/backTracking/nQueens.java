import java.util.*;
public class nQueens{
    public static void printBoard(char[][] board){
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
    }

    public static void BackTracking(char[][] board,int i,int j,int n){

        if(i==n){
            printBoard(board);
            return;
        }

        for(int col=0;col<n;col++){
            if(legal(board,i,col,n)){
                board[i][col]='Q';
                BackTracking(board, i+1, 0, n);
                board[i][col]='.';
            }
           

        }

    }

    public static boolean legal(char[][] board,int row,int col,int n){
        for(int i=0;i<row;i++){
            if(board[i][col]=='Q') return false;
        }

        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q') return false;
        }

        for(int i=row-1,j=col+1;i>=0 && j<n;i--,j++){
            if(board[i][j]=='Q') return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        char[][] board=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i], '.');
        }

        BackTracking(board,0,0,n);
    }
}