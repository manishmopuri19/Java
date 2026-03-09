import java.util.*;
public class stringoperation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string");
        String str=sc.nextLine();
        
        //to find the length of the string
        int a=str.length();
        System.out.println(a);

        //to get access to the specific character in a string here we use the for loop to get the access of each element and we can perform 
        //what ever we can do with individuals
        char ch=str.charAt(0);
        String sub="";
        System.out.println(ch);
        for(int i=0;i<str.length();i++){
            char ch1=str.charAt(i);
            System.out.println(ch1);
            if(ch=='a'){
                sub= str.substring(ch,ch+1);
            }
            System.out.println(sub);
        }
        

        
        



    }
    
}
