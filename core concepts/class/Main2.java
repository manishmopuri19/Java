class Car{
    String model;
    String brand;
    int price;
             Car(String model){
        this.model=model;
        System.out.println("the model of car is:- "+model);
        System.out.println("---------------------------------------------------------------- " );

    }

    
    Car(String model,String brand){
        this.model=model;
        this.brand=brand;
        System.out.println("the model of car is:- "+model);
        System.out.println("the brand of car is:- "+brand);
        System.out.println("---------------------------------------------------------------- " );

    }
    Car(String model,String brand,int price){
        this.model=model;
        this.brand=brand;
        this.price=price;

        System.out.println("the model of car is:- "+model);
        System.out.println("the brand of car is:- "+brand);
        System.out.println("the price of car is:- "+price);
        System.out.println("---------------------------------------------------------------- " );

    }

    class Features{
        String fuel_type;
        String transmission;

        Features(String fuel_type, String tranmission){
            this.fuel_type=fuel_type;
            this.transmission=tranmission;
        }
        void displayFeatures(){
            System.out.println("the fuel type is :- "+fuel_type);
            System.out.println("the transmission type is :- "+transmission);
            System.out.println("---------------------------------------------------------------- " );
        }
    }
}

public class Main2{
    public static void main(String[] args) {
        Car car=new Car("curv");
        Car car1=new Car("m1","benz");
        Car car2=new Car("supra MD5", "toyata", 20000000);
        Car.Features featur=car.new Features("petrol", "manual");
        featur.displayFeatures();
    }
}