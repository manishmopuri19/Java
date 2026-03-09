package logics;

public class Reverse_of_sentence {
    public static void main(String[] args) {
        String word="     Manish       is       scientist     "; 
        String clean="";
        String final_clean="";

        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(ch==' '){
                if(i==0 || word.charAt(i-1)==' '){
                    continue;
                }
            }
            clean+=ch;

        }
        
        for(int i=0;i<word.length();i++){
            char ch=clean.charAt(i);
            if(i==clean.length()-1 && ch==' ' ){
                break;
            }
            final_clean+=ch;
        }
        System.out.println(clean);


        String rev="";
        int end=final_clean.length();

        for(int i=final_clean.length()-1;i>=0;i--){
            char ch=final_clean.charAt(i);
            if(ch==' '){
                for(int j=i+1;j<end;j++){
                    rev+=final_clean.charAt(j);
                }
                rev+=' ';
                end=i;
            }
        }
          

        for(int i=0;i<end;i++){
            rev+=final_clean.charAt(i);
        }

        System.out.println(rev);
    }
}
