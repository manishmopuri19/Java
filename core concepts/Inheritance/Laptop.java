package Inheritance;

public interface Laptop {

    
    public void browsing();
    public void editing();
    public void coding();

    default void gaming(){
        System.out.println("basic gaming");
    }
}

interface Laptop1 {
default void copy(){
    System.out.println("this laptop can copy");
}
default void paste(){
    System.out.println("this laptop can paste");
}
default void cut(){
    System.out.println("this laptop can cut");
}

    
}
class Lenovo implements Laptop,Laptop1{
    @Override
    public void browsing(){
        System.out.println("this is lenovo browsing");
    }

    @Override
    public void editing(){
        System.out.println("this is lenovo editing");
    }
    @Override
    public void coding(){
        System.out.println("this is lenovo coding");

    }
    

}
class Main{
    public static void main(String[] args) {
        Lenovo l=new Lenovo();
        l.gaming();
        l.copy();
        l.browsing();
        l.coding();
        l.editing();
    }
}

