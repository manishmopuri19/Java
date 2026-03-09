
import java.util.Scanner;
public class array {
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();

        int[] arr =new int[size];

System.out.println("enter the "+size+" values");
for(int i=0;i<size;i++){
    arr[i]=sc.nextInt();
}
System.out.println("the output is");
for(int x:arr){
  
    System.out.println(x);
}

sc.close();
    }
}



