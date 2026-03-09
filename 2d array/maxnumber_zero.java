import java.util.Scanner;
public class maxnumber_zero {
    public static void main(String[] args) {
       
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();
        int[][] mat=new int[size][size];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                mat[i][j]=sc.nextInt();
            }
        }
       
         
         for(int k=0;k<3;k++){
            int max=Integer.MIN_VALUE;
            int row=0;
            int col=0;
           
         for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(mat[i][j]>max){
                    max=mat[i][j];
                   row=i;
                   col=j;     
                    }
            }
         }
         mat[row][col]=0;
        
        }
        
        System.out.println("the output");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
sc.close();
    }
}
