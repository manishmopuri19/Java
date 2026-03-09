// package practice.practiceexamples;

// import java.util.Scanner;

// public class MagicSquare {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int rows=sc.nextInt();
//         int cols=rows;
//         int[][] mat=new int[rows][cols];

//         for(int i=0;i<rows;i++){
//             for(int j=0;j<cols;j++){
//                 mat[i][j]=sc.nextInt();
//             }
//         }
//         int row_sum=0;
//         int ref=0;
//         int col_sum=0;
//         int n=1;
//         int left_dia=0;
//         int right_dia=0;
//         while(n==1){
//             for(int i=0;i<rows;i++){
//                 for(int j=0;j<cols;j++){
//                    row_sum+=mat[i][j];
//                     col_sum+=mat[j][i];
//                 if(row_sum==col_sum){
//                     ref=row_sum;
//                 }
//                 else return;
//             }
//             for(int i=0;i<rows;i++){
//                 left_dia+=mat[i][i];
//             }
//             if(left_dia!=ref){
//                 return;
//             }
            // for(int i=0;i<rows;i++){
            //     for(int j=cols-1;;){
            //         while(i<=rows && j>=0){
            //             right_dia+=mat[i--][j--];
                        
            //         }
            //     }
            // }
            
//         }
//     }
//     }
// }