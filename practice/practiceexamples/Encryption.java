import java.util.*;
public class Encryption {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        int weight=sc.nextInt();
        int Total_weight=0;
        String fi_word="";
        for(int i=0;i<word.length();i++){
            
            int val=(int)word.charAt(i);
           
            Total_weight+=val;
            
            if(Total_weight<=weight){
                fi_word+=word.charAt(i);
                continue;
                
            }
            else{
                System.out.println(fi_word);
                break;
            }
        }
        sc.close();
    }
}
