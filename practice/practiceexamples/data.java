import java.util.Scanner;
public class data {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the data");
        int n=sc.nextInt();
        String binarystring =Integer.toBinaryString(n);
        System.out.println("the data "+n+ " after converting the into binary");

        System.out.println(binarystring);
        StringBuilder encru =new StringBuilder();
        int count=0;     

        for(int i=0;i<binarystring.length();i++){
            encru.append(binarystring.charAt(i));
            count++;
            if(count==5){
                encru.append('1');
                count=0;

            }
        }
        System.out.println("after encrypying the data");
        System.out.println(encru);
        StringBuilder decru =new StringBuilder();
        count=0;
        for(int i=0;i<encru.length();i++){
            decru.append(encru.charAt(i));
            count++;
            if(count==6){
               decru.deleteCharAt(decru.length()-1);
                count=0;
            }
    

        }
        System.out.println("the data after the decrpytion");
        System.out.println("decru");
        int decru2=Integer.parseInt(decru.toString(),2);
        System.out.println(decru2);
        if(n==decru2){
            System.out.println("the message recieved correctly");
        }
        else{
            System.out.println("there is an error in decruption");
        }
        sc.close();
        
    }
    
}
