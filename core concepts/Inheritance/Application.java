
class Guest{
    //guest only read the data
    String name;
   int num=10;
  
    Guest(String name){
        this.name=name;
    }
   void read(){
    System.out.println(name+" read the data....");
    }
}

class User extends Guest{

    //he can read the data and interact with it.
     
    @Override
    
    void read(){
        System.out.println("this is overrided read");
    }
    User(String name){
        super(name);
    }
    void interact(){
      
        System.out.println(name+" liked the images...");
    }
}

class dev extends User{
// he can read interact and write the data.
dev(String name){
    super(name);
}

void write(){
    System.out.println(name+" write the data ");
}

}

class Admin extends dev{
    //he can write ,read, interact, modify and terminate the data.
    Admin(String name){
        super(name);
    }
    void modify(){
        System.out.println(name+" modifies the data...");
    }

    void treminate(){
        System.out.println("Admin he can also terminate the data...");
    }
}


public class Application {
    public static void main(String[] args) {
        Guest g=new Guest("Guest");
        User u=new User("User");
        dev d=new dev("Dev");
        Admin a=new Admin("Admin");

        g.read();
        
        System.out.println("=========================================================");
        u.interact();
        u.read();
       System.out.println("=========================================================");
        d.write();
        d.read();
        d.interact();
      System.out.println("=========================================================");
        a.treminate();
        a.modify();
        a.read();
        a.interact();
        a.write();
    }
}
