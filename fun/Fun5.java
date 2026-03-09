public class Fun5 {
    public static void main(String[] args) {
        String str="           the name    is    a an manish and thedakan     ";
       String result=str.replaceAll("the", "");
        result=result.replaceAll("an", "");
      result=result.replaceAll("a", "");

       String final2=result.replaceAll("\s+", " ");
       final2=final2.trim();
       System.out.println(final2);

    }
}
