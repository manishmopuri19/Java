import java.util.Scanner;
//The total matrix sort.
public class totalmatrixsort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of matrix");
        int size=sc.nextInt();
        int[] arr2=new int[size*size];
        int[][] arr=new int[size][size];
        System.out.println("enter the elements into the matrix");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                arr[i][j]=sc.nextInt();
            }
        }
       //passing element into the arr
int im=0;
    for(int k=0;k<size;k++){
        for(int j=0;j<size;j++){
            arr2[im++]=arr[k][j];
            
        }
    }


for(int i=0;i<arr2.length-1;i++){
    for(int j=i+1;j<arr2.length;j++){
        if(arr2[i]>arr2[j]){
            int temp=arr2[i];
            arr2[i]=arr2[j];
            arr2[j]=temp;
        }
    }
}
int im2=0;
    for(int k=0;k<size;k++){
        for(int j=0;j<size;j++){
            arr[k][j]=arr2[im2++];
            
        }
    }


System.out.println("the matrix after the sorting");
for(int i=0;i<size;i++){
    for(int j=0;j<size;j++){
        System.out.print(arr[i][j]+" ");
    }
    System.out.println();
}
sc.close();
    }
}
