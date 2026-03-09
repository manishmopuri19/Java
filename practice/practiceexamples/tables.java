import java.util.Scanner;
class tables {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the table you want");
        int n=sc.nextInt();
        System.out.println("the table values are ");
        for(int i=1;i<=20;i++){
            int b=n*i;
            System.out.println(+n+ "*" +i+ "=" +b);
           
        }
        sc.close();
    }
}
