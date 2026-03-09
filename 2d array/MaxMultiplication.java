import java.util.Scanner;
public class MaxMultiplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size");
        int size=sc.nextInt();

        int [][] arr=new int[size][size];
        System.out.println("enter the elements into matrix");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                arr[i][j]=sc.nextInt();
            }
        }
    int n=2;
    int mul=1;
    
     
        for(int k=0;k<n;k++){
            int max=Integer.MIN_VALUE;
            int p1=0;
            int p2=0;
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(max<arr[i][j]){
                    max=arr[i][j];
                     p1=i;
                     p2=j;
                }
            }
        }
        mul=mul*max;
        arr[p1][p2]=0;
       
    }
    System.out.println(mul);

    }
}
