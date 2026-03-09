import java.util.Scanner;
public class WordReverse {
    public static void main(String[] args) {
        String sen="My     name    is    Manish";

        String new_sen="";

        int point=0;
        for(int i=0;i<sen.length();i++){
            char ch=sen.charAt(i);
            if(ch==' '&& sen.charAt(i-1)==' '){
                point=i+1;
                continue;
            }
           else if(i==sen.length()-1){
                for(int j=i;j>=point;j--){
                    char c=sen.charAt(j);
                    new_sen+=c;
                }
            }
            else if(ch==' '){
                for(int j=i-1;j>=point;j--){
                    char c=sen.charAt(j);
                    new_sen+=c;
                }
            new_sen+=" ";
            point=i+1;
            } 
        }
        System.out.println(new_sen);  
    }
}