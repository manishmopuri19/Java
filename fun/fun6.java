public class fun6 {
    public static boolean is_num(String string,int max){
       try {
         Integer.parseInt(string);
        return true;
       } catch (NumberFormatException e) {
        return false;
       }
    }
    public static void main(String[] args) {
        String str="He scored 89.5 in math, 76 in science, and 91 in English";
        String[] arr=str.split("\\s+");
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for (String string : arr) {
            if(is_num(string,max)){
             int num=Integer.parseInt(string);
             if(num>max){
                max=num;
             }
             if(num<min){
                min=num;
             }
            }
        }
        System.out.println(max);
        System.out.println(min);
    }
}
