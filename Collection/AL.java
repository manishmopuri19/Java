//List	----add(), get(), remove(), set(), size()
import java.util.*;

public class AL{
    public static void main(String[] args) {
   // List<Integer> Arr=new ArrayList<>();
  //  String name="manish";
     StringBuilder sb=new StringBuilder();
  //   sb.append(name);
  //   System.out.println(sb);
  //   System.out.println(sb.charAt(0));
  //   sb.append("\n").append(name);
  //   System.out.println(sb);

    Scanner sc=new Scanner(System.in);
    while(sc.hasNextLine()){
      sb.append(sc.nextLine()).append("\n");
    }
    System.out.println(sb);
    String str=sb.toString();
    int count=0;
    for(int i=0;i<str.length();i++){
      if(str.charAt(i) == '\n'){
        count++;
      }
    }
    System.out.println(count);
  }
}
