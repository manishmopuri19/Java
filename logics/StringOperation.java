package logics;

public class StringOperation {
    public static void main(String[] args) {
        String str="       akash    is      my     friend            ";
        String clean="";
        String final_clean="";

        // to get clean sentence
        for(int i=0;i<str.length();i++){
            char current=str.charAt(i);
            if(current==' '){
                if(i==0|| str.charAt(i-1)==' '){
                    continue;
                }
                
            }
            clean+=current;
            
        }
        for(int i=0;i<clean.length();i++){
            if(i==clean.length()-1 && clean.charAt(i)==' '){
                break;
            }   
            final_clean+=clean.charAt(i);
        }
        System.out.println("the clean sentence is  ");
        System.out.println(clean);


        //the reverse of the sentence
        String rev="";
        int end=final_clean.length();
        for(int i=final_clean.length()-1;i>=0;i--){
            char ch1=final_clean.charAt(i);
            if(ch1==' '){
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
        System.out.println("the reverse of the string is");
        System.out.println(rev);

        //count of words and spaces
        int word_count=1;
        int space_count=0;
        for(int i=0;i<rev.length();i++){
            if(rev.charAt(i)==' '){
                word_count++;
                space_count++;
            }
        }
        System.out.println("the word count is "+word_count);
        System.out.println("the space count is "+space_count);
    }
}
