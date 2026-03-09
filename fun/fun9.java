import java.util.*;
public class fun9 {
    public static void main(String[] args) {
        String sen="manish!      198 @# 897 man";
        List<Integer> int_arr=new ArrayList<>();
        List<String> word_arr=new ArrayList<>();
        List<Character> sym_arr=new ArrayList<>();

        int digits=0;
        String words="";
        sen=sen.replaceAll("\\s+", " ").trim();
        sen+=" ";
        for(int i=0;i<sen.length();i++){
            char ch=sen.charAt(i);
            if(ch>='0' && ch<='9'){
                digits=digits*10+(ch-'0');
            }
            else if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')){
                words+=ch;
            }
            else if(ch==' '){
                if(digits>0){
                    int_arr.add(digits);
                    digits=0;
                }
                if(words.length()>0){
                    word_arr.add(words);
                    words="";
                }
               
            }
            else{
                sym_arr.add(ch);
            }
        }
        System.out.println(int_arr);
        System.out.println(word_arr);
        System.out.println(sym_arr);

        int_arr=new LinkedList<>(int_arr);
        System.out.println(int_arr);
    }
}
