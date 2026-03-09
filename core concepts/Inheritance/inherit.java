
 class Vehicle{
    String brand;
    String model;
    int tiers;
    Vehicle(String brand, String model, int tiers){
        this.brand=brand;
        this.model=model;
        this.tiers=tiers;
    }
    void Strat(){
        System.out.println("stating.........");

    }

    void breaks(){
        System.out.println("break applied....");
    }

    void gear(){
        System.out.println("grea shifted....");
    }

}

class cars extends Vehicle{
   cars(String brand,String model,int tiers){
    super(brand, model, tiers);
   }

    void type(){
        System.out.println("this is four wheeler ");
    }

}

public class inherit{
    public static void main(String[] args) {
        cars c=new cars("tata","curv",4);
        c.Strat();
   
    
}
}

