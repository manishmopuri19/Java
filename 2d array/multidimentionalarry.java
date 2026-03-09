import java.util.Scanner;
//The martrix sorting on rows

public class multidimentionalarry {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();

        int[][] arr=new int[size][size];
        System.out.println("enter the values to the matrix");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("the matrix you entered");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
               System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        for(int k=0;k<size;k++){
        for(int i=0;i<size;i++){
            for(int j=0;j<size-1;j++){
                
                if(arr[i][j]>arr[i][j+1]){
                    int temp=arr[i][j];
                    arr[i][j]=arr[i][j+1];
                    arr[i][j+1]=temp;
                }
            
            }
        }
        }
        System.out.println("the matrix after sorting");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
               System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

sc.close();
    }
}
