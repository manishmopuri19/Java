import java.util.*;
public class AllSubSets {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();
        List<String> lst=new ArrayList<String>() {
            
        };

        subSets("",str,lst);
        System.out.println(lst);
    }

    static void subSets(String sub, String str,List<String> lst) {
       if(str.isEmpty()){
        lst.add(sub);
        return;
       }

       subSets(sub, str.substring(1), lst);
       subSets(sub+str.charAt(0),str.substring(1), lst);
       

    }
}
