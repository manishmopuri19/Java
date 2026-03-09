import java.util.Scanner;;
public class maximun_and_minimum_of_matrix {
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
        int max=Integer.MAX_VALUE;
        int sec_max=Integer.MIN_VALUE;
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(mat[i][j]>max){
                    sec_max=max;
                    max=mat[i][j];
                  
                }
                else if(mat[i][j]>sec_max && mat[i][j]<max){   
                    sec_max=mat[i][j];
                }
            }
        }
        System.out.println("the max element of matrix is "+max);
        System.out.println("the second max element of matrix is "+sec_max);
        sc.close();
    }
}
