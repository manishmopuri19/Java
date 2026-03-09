package Cp;

import java.util.Arrays;
import java.util.Scanner;

public class String_num_count {
    
          public static boolean is_num(String word){
            try{
            Integer.parseInt(word);
            return true;
            }
            catch(NumberFormatException e){
                return false;
            }
        }
        public static boolean is_decimal(String word){
            try{
                Double.parseDouble(word);
                return true;
            }
            catch(NumberFormatException e){
                return false;
            }
        }
        
    
        
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int word_count=0;
        int num_count=0;
        int deci_count=0;

        str=str.replace("\\s+"," ").trim().replace("[,\\.]", "");
        String[] arr=str.split("\\s+");
        System.out.println(Arrays.toString(arr));
        for (String word : arr) {
            if(is_num(word)){
                num_count++;
            }
            else if (is_decimal(word)) {
                deci_count++;
                
            } else {
                word_count++;  
            }
            
        }
       System.out.println("word "+word_count);
       System.out.println("number "+num_count);
       System.out.println("decimal "+deci_count);
        
    }
}
