import java.util.*;
public class subSetsInSorted {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();
        ArrayList<String> lst=new ArrayList<>();

    GenerateSubstes("",str,lst);

    System.out.println(lst);

    }
    public static void GenerateSubstes(String res,String str,ArrayList<String> lst){
        if(str.isEmpty()){
            lst.add(res);
            return;
        }

        GenerateSubstes(res, str.substring(1), lst);
        GenerateSubstes(res+str.charAt(0), str.substring(1), lst);
    }
}
