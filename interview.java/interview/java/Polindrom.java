package interview.java;

public class Polindrom {
    public static void main(String[] args) {
        String str="racecar";
        boolean ispolindrrome=true;
        int i=0;
        int j=str.length()-1;
        while(i>j ){
            char ch1=str.charAt(i);
            char ch2=str.charAt(j);
            if(ch1==ch2){
                ispolindrrome=true;
            }
            else{
                ispolindrrome=false;
                break;
            }
            i++;
            j--;
        }
        if(ispolindrrome==true){
            System.out.println("polindrome");
        }
        else{
            System.out.println("not a polindrome");
        }
    }
}
