package interview.java;
public class Reverse_Word {
    public static void main(String[] args) {
        String word="   Manish is good     ";
        String clean="";
        String final_clean="";
        String reverse="";
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
                if(ch==' '){
                    if(i==0 || ch==word.charAt(i-1)){
                        continue;
                    }
                }
                clean+=ch;
        }
        for(int i=0;i<clean.length();i++){
            char ch=clean.charAt(i);
            if(i==clean.length()-1 && ch==' '){
                break;
            }
            final_clean+=ch;
        }
        int point=0;
        final_clean+=' ';
        for(int i=point;i<final_clean.length();i++){
            char ch=final_clean.charAt(i);
            if(ch==' '){
                for(int j=i-1;j>=point;j--){
                    char ch2=final_clean.charAt(j);
                    reverse+=ch2;
                   

                }
                reverse+=' ';
                point=i+1;
                
            }  
                      
        }
      
        System.out.println(reverse);
    }
}
