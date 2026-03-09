public class Class1{
    //It is the class area when class in java is defined as blue print of the object where it contains fields and method
    //Without object is created the class is nothing.

    String name;
    int age;
    int roll;                      //instance varibles(feilds).
   
    void display(int a){
         System.out.println("excuted "+a);    //methods
         System.out.println(name);
         System.out.println(age);
         System.out.println(roll);
     
    }
    public static void main(String[] args) {
        Class1 cls=new Class1();   //It is the object creation by this java can understand its time to create memory and load the class
        cls.name="manish";
        cls.age=20;
        cls.roll=213;
        cls.display(10);
        
    }
}
