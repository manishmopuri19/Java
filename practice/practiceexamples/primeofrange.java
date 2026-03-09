import java.util.Scanner;
public class primeofrange {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int rangecount=0;
        System.out.println("enter the number to start");
        int M=sc.nextInt();

        System.out.println("enter the number of iterations");
        int N=sc.nextInt();

        for(int i=1;i>0;i++){
            int count=0;
            for(int a=1;a<M;a++){
                if(M%a==0){
                    count++;
                }
            }
                if(count<=2){
                    System.out.println(M);
                    rangecount++;
         
            }
                   
            if(rangecount==N){
                break;
            }
            else{
                M++;
            }
        }
        sc.close();
    }
}
