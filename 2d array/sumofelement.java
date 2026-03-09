import java.util.Scanner;
public class sumofelement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();

        int[][] mat =new int[size][size];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                mat[i][j]=sc.nextInt();
            }
        }
        int sum=0;
        int even_sum=0;
        int odd_sum=0;
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                sum=sum+mat[i][j];
                if(mat[i][j]%2==0){
                    even_sum=even_sum+mat[i][j];
                }
                else{
                    odd_sum=odd_sum+mat[i][j];
                }

            }
        }
        System.out.println("total sum :-"+sum);
        System.out.println("total even sum :-"+even_sum);
        System.out.println("total odd sum :-"+odd_sum);
        sc.close();
    }
}
