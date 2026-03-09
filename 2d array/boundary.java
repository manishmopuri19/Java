import java.util.Scanner;
public class boundary {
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
        
        System.out.println("the boundaries of the matrix");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
              if(i==0 || j==0 || i==size-1 || j==size-1){
                System.out.print(mat[i][j]);
              }
              else{
                System.out.print(" ");
              }
            }
            System.out.println();
        }
        sc.close();
}
}
