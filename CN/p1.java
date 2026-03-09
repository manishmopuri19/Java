import java.util.*;
public class p1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String str=sc.nextLine();

        HashMap<Character,Integer> map=new HashMap<>();

        for(int i=0;i<str.length();i++){
           map.put(str.charAt(i),map.getOrDefault(str.charAt(i), 0)+1);
        }
        if(map.containsKey('a')){
        System.out.println("yes");
        }
        System.out.println(map);
        System.out.println(map.get('a'));
    }
}
