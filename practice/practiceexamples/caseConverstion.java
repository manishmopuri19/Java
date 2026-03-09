import java.util.*;
public class caseConverstion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String First_name=sc.next();
        String Second_name=sc.next();
        String f="";
        
        //Upper to lower
        for(int i=0;i<First_name.length();i++){
            if(First_name.charAt(i)>='A'&& First_name.charAt(i)<='Z'){
                f+=First_name.charAt(i)+36;
            }
            else{
                f+=First_name.charAt(i);
            }
        }

        f+=" ";
        //Lower to Upper case

        for(int i=0;i<Second_name.length();i++){
            if(Second_name.charAt(i)>='a'&& Second_name.charAt(i)<='z'){
                f+=Second_name.charAt(i)-36;
            }
            else{
                f+=Second_name.charAt(i);
            }
        }
        System.out.println(f);
        sc.close();
    }
}
