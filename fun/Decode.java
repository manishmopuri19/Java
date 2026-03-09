public class Decode {
    public static void main(String[] args) {
        String word="a5b4c6d7e10";
        int val=0;
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            i++;
            while(i<word.length() && Character.isDigit(ch)){
                val=val*10+(ch-'0');
                i++;
            }
            for(int j=0;j<val;j++){
                System.out.println(ch);
            }
            val=0;
            i--;
        }
    }
}
