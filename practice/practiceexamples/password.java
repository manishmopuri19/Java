import java.util.Scanner;
public class password {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      System.out.println("enter the password ");
      String a=sc.nextLine();
      for(int i=1;i<3;i++){
        System.out.println("password ");
        String b=sc.nextLine();
       if(a.equals(b)){
    System.out.println("your are welcome");
    
    sc.close();
    break;

           }
          
          else{
               System.out.println("try again");
           }
      }
    }
}
