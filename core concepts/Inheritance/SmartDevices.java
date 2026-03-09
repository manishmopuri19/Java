package Inheritance;
public interface SmartDevices {
   public void on();
   public void off();
   default void connection(){
    System.out.println("The devices is connected to wifi.........");
   }
   static void ip(){
    System.out.println("The ip configuration is good........");
   }
}
class Smart_fan implements SmartDevices{  
    String device_name;
    private String StaticIp="10.10.10.14";

    public String getStaticIp(){
        return StaticIp;
    }

    Smart_fan(String device_name){
        this.device_name=device_name;
    }
    @Override
   public void on(){
        System.out.println("The "+device_name+" is ON");
       
    }
    @Override
    public void off(){
        System.out.println("The "+device_name+" is OFF");
    }
    @Override
    public void connection() { 
       // SmartDevices.super.connection();
        System.out.println("The "+device_name+" is connected to wifi");
    }
}
class Smart_light implements SmartDevices{
     String device_name;
     private String StaticIp="11.11.12.14";

     Smart_light(String device_name){
        this.device_name=device_name;
     }

     public String getStaticIp(){
        return StaticIp;
    }
    @Override
   public void on(){
        System.out.println("The "+device_name+" is ON");
    }
    @Override
    public void off(){
        System.out.println("The "+device_name+" is OFF");
    }
    @Override
    public void connection() {
       // SmartDevices.super.connection();
        System.out.println("The "+device_name+" is connected to wifi");
    }
}

class Smart_ac implements SmartDevices{
     String device_name;
     private String StaticIp="123.154.156.14";
     Smart_ac(String device_name){
        this.device_name=device_name;
     }
     public String getStaticIp(){
       return StaticIp;
    }
    @Override
   public void on(){
        System.out.println("The "+device_name+" is ON");
    }
    @Override
    public void off(){
        System.out.println("The "+device_name+" is OFF");
    }
    @Override
    public void connection() {
       // SmartDevices.super.connection();
        System.out.println("The "+device_name+" is connected to wifi");
    }
}
class SmartWorking{
    public static void main(String[] args) {
        Smart_fan fan=new Smart_fan("Fan");
        Smart_light light=new Smart_light("Light");
        Smart_ac ac=new Smart_ac("Ac");
        boolean[] b_arr=new boolean[3];
        int[] arr={1,2,3,1,2,3,1,2,3};

        SmartDevices.ip();
        System.out.println("The Ip address of the fan is "+fan.getStaticIp());
        System.out.println("The Ip address of the Light is "+light.getStaticIp());
        System.out.println("The Ip address of the ac is "+light.getStaticIp());
        System.out.println("=====================================");
        fan.connection();
        light.connection();
        ac.connection();
        System.out.println("=====================================");
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
            if(b_arr[0]==false){
                fan.on();
                b_arr[0]=true;
            }
            else{
                fan.off();
                b_arr[0]=false;
            }
        }
        if(arr[i]==2){
            if(b_arr[1]==false){
                light.on();
                b_arr[1]=true;
            }
            else{
                light.off();
                b_arr[1]=false;
            }
        }
        if(arr[i]==3){
            if(b_arr[2]==false){
                ac.on();
                b_arr[2]=true;
            }
            else{
                ac.off();
                b_arr[2]=false;
            }
        }
        }
    }
}