package logics;

public class First_N0n_Repeting {
    public static void main(String[] args) {
        String word="aaaabbbccd";
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(i==0 && ch!=word.charAt(i+1)){
                System.out.println(ch);
                break;
            }
            if(i==word.length()-1 && ch!=word.charAt(i-1) ){
                System.out.println(ch);
                break;
            }
            if(i>0 && ch!=word.charAt(i-1) && ch!=word.charAt(i+1)){
                System.out.println(ch);
                break;
            }
            
        }
    }
}
