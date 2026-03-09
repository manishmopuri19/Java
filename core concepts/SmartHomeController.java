import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;
public interface SmartHomeController {
    public void on();
    public void off();
}

abstract class DeviceInfo implements SmartHomeController{
    protected String name;
    protected String Static_ip;
    protected String Status;
    protected String serial_id;

    public String getserial_id(){
        return serial_id;
    }
    public String getname(){
        return name;
    }
    public String getStatic_ip(){
        return Static_ip;
    }
    public String getStatus(){
        return Status;
    }
    public void setStatus(String status){
        this.Status=status;
    }
    @Override
    public void on(){
        System.out.println("The "+name+" is ON");
    }
    @Override
    public void off(){
        System.out.println("The "+name+" is off");
    }
}
class Smart_fan extends DeviceInfo {

    public Smart_fan(){
    super.name="Fan";
    super.Static_ip="123.12.12.1";
    super.Status="off";
    super.serial_id="111";
    }

}

class Smart_light extends DeviceInfo  {
    
    public Smart_light(){
    super.name="Light";
    super.Static_ip="10.12.1.1";
    super.Status="off";
    super.serial_id="112";
    }
}

class Smart_ac extends DeviceInfo {

    public Smart_ac(){
     super.name="Ac";
     super.Static_ip="190.121.21.41";
     super.Status="on";
     super.serial_id="113";
    }
}
class Smart_tv extends DeviceInfo {
    public Smart_tv(){
    super.name="Tv";
    super.Static_ip="129.255.20.4";
    super.Status="on";
    super.serial_id="114";
    }
   
    public void channel(){
        System.out.println("channel is changed");
    }
}
class Oven extends DeviceInfo{

     public Oven(){
        super.name="oven";
        super.Static_ip="10.9.9.7";
        super.Status="on";
        super.serial_id="115";
    }

    public void temp(){
        System.out.println("the temparature is 30 degrees");
    } 

}

class SmartHomeController_excution{
    public static void main(String[] args) throws IOException {
        
        ArrayList<DeviceInfo> devices=new ArrayList<>();

        devices.add(new Smart_fan());
        devices.add(new Smart_light());
        devices.add(new Smart_ac());
        devices.add(new Smart_tv());
        devices.add(new Oven());
        // DeviceInfo[] devices={new Smart_fan(),new Smart_light(),new Smart_ac(),new Smart_tv()};
        
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the device you want to use");
        String devicename=sc.nextLine();
       for(int i=0;i<devices.size();i++){
         if(devices.get(i).name.equalsIgnoreCase(devicename) && devicename.equalsIgnoreCase("tv") ){

            if(devices.get(i).getStatus().equalsIgnoreCase("off")){
           devices.get(i).on();
            devices.get(i).setStatus("on");
            }
            else if(devices.get(i).getStatus().equalsIgnoreCase("on")){
                System.out.println("1.OFF           2.Change Channel");
                int n=sc.nextInt();
                switch (n){
                    case 1:
                    devices.get(i).off();
                    devices.get(i).setStatus("off");

                    break;
                    case 2:
                    if(devices.get(i) instanceof Smart_tv){
                        Smart_tv tv=(Smart_tv) devices.get(i);
                        tv.channel();
                    }
                }
                
            }
        }
        else if(devices.get(i).name.equalsIgnoreCase(devicename) && devices.get(i).name.equalsIgnoreCase("oven")){
            if (devices.get(i).getStatus().equalsIgnoreCase("off")) {
                devices.get(i).on();
               devices.get(i).setStatus("on");
            }
            else if(devices.get(i).getStatus().equalsIgnoreCase("on")){
                System.out.println("1.off             2.see temparature");
                int oven_in=sc.nextInt();

                switch(oven_in){
                    case 1:
                    devices.get(i).off();
                    devices.get(i).setStatus("off");
                    break;

                    case 2:
                    Oven ov=(Oven) devices.get(i);
                    ov.temp();
                }
            }
        }
        else if(devices.get(i).name.equalsIgnoreCase(devicename)){
            if(devices.get(i).getStatus().equalsIgnoreCase("off")){
               devices.get(i).on();
                devices.get(i).setStatus("on");
            }
            else {
               devices.get(i).off();
               devices.get(i).setStatus("off");
            }
        }
       }
       sc.close();
       System.out.println(devices.get(0).Static_ip);
       System.out.println(devices.get(1).Static_ip);
       System.out.println(devices.get(2).Static_ip);
       System.out.println(devices.get(3).Static_ip);
       
    }
}