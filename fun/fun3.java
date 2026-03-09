import java.util.Scanner;
public class fun3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int size=2;
        int val=0;
        
        int[][] arr=new int[size][size];
        int[][] arr2=new int[size][size];
        int[][] mul=new int[size][size];

        for(int i=0;i<arr.length;i++){
            for(int k=0;k<arr.length;k++){
                arr[i][k]=sc.nextInt();
            }
        }

        for(int i=0;i<arr.length;i++){
            for(int k=0;k<arr.length;k++){
                arr2[i][k]=sc.nextInt();
            }
        }
for(int i=0;i<arr.length;i++){
    for(int j=0;j<arr.length;j++){
        val=0;
        for(int k=0;k<arr.length;k++){
            val=val+arr[i][k]*arr2[k][j];
        }
        mul[i][j]=val;
    }
}
    
        for(int c=0;c<arr.length;c++){
            for(int d=0;d<arr.length;d++){
                System.out.print(mul[c][d]+" ");
            }
            System.out.println();
        }

    sc.close();
    }
}
