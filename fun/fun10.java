public class fun10 {
    public static boolean is_polin(String word){
        int left=0;
        int right=word.length()-1;
        while (left<right) {
            if(word.charAt(left)!=word.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args) {
        String sen="    madam     racecar apple     level deed noon   hello    aka ";
        sen=sen.replaceAll("\\s+", " ").trim();
        String[] str=sen.split("\\s");
        for (String word : str) {
            if(is_polin(word)) System.out.println(word);
        }
    }
}
