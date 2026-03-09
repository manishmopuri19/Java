package Cp.Recursion;

public class Vowelcount {
    static int vowel(String word,int ind,int count){
        if(ind==-1)
        return 0;

        if(word.charAt(ind)=='a'||word.charAt(ind)=='e'||word.charAt(ind)=='i'||word.charAt(ind)=='o'||word.charAt(ind)=='u'){
            return count+1+vowel(word, ind-1, count);
        }
        return vowel(word, ind-1, count);
        
    }
    public static void main(String[] args) {
        String word="abcdeipo";
        word=word.toLowerCase();
        int count=0;
        int con=vowel(word,word.length()-1, count);
        System.out.println(con);
    }
}
