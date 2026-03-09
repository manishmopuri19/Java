//import java.util.*;

public class Advance_Exercise1 {
    static{
        System.out.println("static intializer");
    }
    
    {
        System.out.println("instance intializer");
    }
    Advance_Exercise1(){
        System.out.println("contructor method");
    }
    public static void main(String[] args) {
        new Advance_Exercise1();
        new Advance_Exercise1();
    }
}
