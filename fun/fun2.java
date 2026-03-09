import java.util.Scanner;
public class fun2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=3;
        int n=3;
        int[][] arr=new int[size][size];
        int mul=1;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int pin1=0;
        int pin2=0;
        int max=Integer.MIN_VALUE;
        for(int a=0;a<n;a++){
            max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i][j]>max){
                    max=arr[i][j];
                    pin1=i;
                    pin2=j;
                }
            }
            
            
        }
        mul=mul*arr[pin1][pin2];
            arr[pin1][pin2]=-1;
    }
    System.out.print(mul);
    }
}
