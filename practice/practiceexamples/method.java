
import java.util.Scanner;
public class method{
      static int manish(int a,int b){
        System.out.println("manish is great");
        return a+b;
    }
     void manish(double f,double g){
       double d=f+g;
        System.out.println(d);
    }
   static void manish(String name){
    System.out.println("hello " +name);
   }

}

    

 class method1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        method d1=new method();

        System.out.println("enter the name");
        String name=sc.nextLine();
        method.manish(name);

        System.out.println("enter the number decimal number");
        double num3=sc.nextDouble();
       double num4=sc.nextDouble();
d1.manish(num3,num4); 

int x=method.manish(15,2324);
System.out.println(x);
int num;
int result=0;
while (x>0) {
num=x%10;
x=x/10;
result=result*10+num;
    
    
}
System.out.println(result);
sc.close();
       
    }
    
}
