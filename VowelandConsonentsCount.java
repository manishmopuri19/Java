import java.util.*;
public class VowelandConsonentsCount {
    static int Vowel(String word,int n,int i,int count){

        if(i==n){
            return count;
        }
         if(word.charAt(i)=='a'||word.charAt(i)=='e'||word.charAt(i)=='i'||word.charAt(i)=='o'||word.charAt(i)=='u'){
            return Vowel(word, n, i+1, count+1);
        }
        return Vowel(word, n, i+1, count);

    }
    static int Conso(String word,int n,int i, int count){
        if(i==n){
            return count;
        }
        if(word.charAt(i)!='a'&& word.charAt(i)!='e'&& word.charAt(i)!='i'&& word.charAt(i)!='o'&& word.charAt(i)!='u'){
            return Conso(word, n, i+1, count+1);
        }
        return Conso(word, n, i+1, count);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String word=sc.nextLine();

        word=word.toLowerCase();
        int vowel_count=Vowel(word,word.length(),0,0);
       int conso_count=Conso(word,word.length(),0,0);
       System.out.println("vowel count is "+vowel_count);
       System.out.println("consonant count is "+conso_count);
    }
}
