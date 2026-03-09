public class fun7 {
    public static void main(String[] args) {
        String str="manish is a good boy !!@# $%{} with 1340 99848 929";
        int alpha_count=0;
        int num_count=0;
        int special_count=0;
        str=str.replaceAll("\\s", "").trim();
        System.out.println(str);
        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);
            if (c>='a' && c<='z') {
                alpha_count++;
            }
            else if(c>='0' && c<='9'){
                num_count++;
            }
            else{
                special_count++;
            }
        }
        System.out.println("alphabet "+alpha_count);
        System.out.println("number "+num_count);
        System.out.println("special "+special_count);
    }
}
