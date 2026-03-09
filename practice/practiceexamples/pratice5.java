import java.util.Scanner;
public class pratice5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size =sc.nextInt();
        int[][] arr=new int[size][size];
        System.out.println("enter the elements into matrix");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                arr[i][j]=sc.nextInt();
            }
        } 
        System.out.println("the output matrix is");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                System.out.print(arr[i][j]+" ");
            }System.out.println();
        }
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(arr[i]==arr[j]){
                    int temp=arr[i][j];
                    arr[i][j]=23;

                }
            }  
        } 
        System.out.println("the output matrix is");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                System.out.print(arr[i][j]+" ");
            }System.out.println();
        }
        for(int i=1;i<size;i++){
            for(int j=1;j<size;j++){
                if(arr[0][0]>arr[i][j]){
                    int temp=arr[0][0];
                    arr[0][0]=arr[i][j];
                    arr[i][j]=temp;
                }
            }

        }

        System.out.println("the output matrix after the swapping is");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
