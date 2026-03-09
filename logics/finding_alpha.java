package logics;

public class finding_alpha {
    public static void main(String[] args) {
        String str="aaaaabbbbcccccdddddaa";
        String word=str+" ";
        int count=1;
        for(int i=1;i<word.length();i++){
          
            char ch=word.charAt(i);
            if(ch==word.charAt(i-1)){
                count++;
            }
            else{
                System.out.println(word.charAt(i-1)+" "+count);
                count=1;
            }
           
        }
       // System.out.println(word.charAt(word.length() - 1) + " " + count);
    }
}
