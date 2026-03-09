
public class Constructor {
    // constructor is a special process where we instialzise the instance variable with the values defined in the object
    String car_colour;
    int car_prize;
    int car_Maxspeed;
    Constructor(String c,int cp,int cs){
       car_colour=c;
       car_prize=cp;
       car_Maxspeed=cs;
       System.out.println(car_colour);
       System.out.println(car_prize);
        System.out.println(car_Maxspeed);
        System.out.println("-----------------------------------------------------------------------");
    }
    public static void main(String[] args){
        Constructor tata=new Constructor("red",2000000,175);
        Constructor ola=new Constructor("white",2000000,195);
        Constructor benz=new Constructor("black",2000000,145);
        
    }
}
