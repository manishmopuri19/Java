//import java.util.Scanner;

class Carsinfo {
    String name;
    int cost;
    String colour;
    double discount;
   
    void display(){
        
        System.out.println("Car name     :- "+name);
        System.out.println("Car cost     :- "+cost);
        System.out.println("Car colour   :- "+colour);
        System.out.println("Car discount :- "+discount);
        System.out.println("-------------------------------------------------------------------");

    }
}
class Main {
public static void main(String[] args) {
    Carsinfo c=new Carsinfo();
    Carsinfo a=new Carsinfo();
    Carsinfo r=new Carsinfo();
    c.name="tata curv";
    a.discount=2.6;
c.display();
a.display();
r.display();

}    
}
