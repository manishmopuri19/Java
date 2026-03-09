package logics;

public class Alphabet_check {
    public static void main(String[] args) {
        String word="aaaabbbbbbcccccdddd ";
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
    }
}
