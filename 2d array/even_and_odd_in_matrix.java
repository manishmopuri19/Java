import java.util.Scanner;
class even_and_odd_in_matrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[][] mat=new int[size][size];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                mat[i][j]=sc.nextInt();
            }
        }
        System.out.println("the outpiut is");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(mat[i][j]%2==0){
                    System.out.println(mat[i][j]+" even no. found at row " +i+ " and column "+j);
                }
                else{
                    System.out.println(mat[i][j]+" odd no. found at row "+i+ " and column "+j);
                }
            }
        }
        sc.close();
    }
}
