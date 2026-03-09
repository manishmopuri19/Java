package Cp.Recursion;

public class ReverseWord {

    String name="jbfje";
    static String Reverse(String word,int ind){

        if(ind==-1){
            return "";
        }
        return word.charAt(ind)+Reverse(word,ind-1);
    }
    public static void main(String[] args){
        String word="manish";

        String rev=Reverse(word,word.length()-1);
        System.out.println(rev);
    }
}
