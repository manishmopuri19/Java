import java.util.Scanner;
public class arraycomparision {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of an array");
        int size=sc.nextInt();
        int[] arr1=new int[size];
        int[] arr2=new int[size];
        System.out.println("enter the elements into an arr1");
        for(int i=0;i<size;i++){
            arr1[i]=sc.nextInt();
        }
        System.out.println("enter the elements into an arr2");
        for(int i=0;i<size;i++){
            arr2[i]=sc.nextInt();
        }
       for(int i=0;i<arr1.length;i++){
        for(int j=0;j<arr2.length;j++){
           if(arr1[i]==arr2[j]){
            System.out.println(+arr1[i]+ "is found in array2");
           }
        }
      
       }
       sc.close();
    }
}
