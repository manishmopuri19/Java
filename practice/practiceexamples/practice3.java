//finding the given arrays are equal or not ingnoring the order
import java.util.Arrays;
import java.util.Scanner;
public class practice3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();

        int[] arr1=new int[size];
        int[] arr2=new int[size];
        int[] arr3=new int[size];
        System.out.println("enter the element into the array1");
        for(int i=0;i<size;i++){
            arr1[i]=sc.nextInt();
        }
        System.out.println("enter the elements into the array2");
        for(int i=0;i<size;i++){
            arr2[i]=sc.nextInt();
        }
        System.out.println("the output is");
        for(int i=0;i<size;i++){
            arr3[i]=arr1[i]*arr2[i];
        }
        System.out.println(Arrays.toString(arr3));
sc.close();
    }
}
 