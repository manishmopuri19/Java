public class DecodeReverse {
    public static void main(String[] args) {
        String word="aaaaabbbbbbcccccddddddddddddddd ";
        int count=1;
        String result="";
        for(int i=1;i<word.length();i++){
            
            char ch=word.charAt(i);
            if(ch==(word.charAt(i-1))){
                count++;
            }
           else{
            result=result+word.charAt(i-1)+count;
            count=1;
           }
        }
        System.out.println(result);
    }
}
