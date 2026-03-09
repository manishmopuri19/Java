import java.util.*;
public class Encryption2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        int n=sc.nextInt();
        String fi_word="";
       // int a=sc.nextInt();
       
        for(int i=0;i<word.length();i++){
            char c=word.charAt(i);
            if((c>='A'&& c<='Z'-n )||(c>='a'&&c<='z'-n)){
                fi_word+=(char)(c+n);
            }
            else if((c>='Z'-n && c<= 'Z')|| (c>='z'-n && c<='z')){
                fi_word+=(char)(c-(26-n));
            }
        }
        System.out.println(fi_word);
        //char d=(char)((c-'a'+4)%26+'a')
        sc.close();
    }
}
