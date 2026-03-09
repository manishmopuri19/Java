import java.util.*;
public class GenerateBraketsTwoType {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int m=sc.nextInt();
        StringBuilder sb=new StringBuilder();
        
        List<String> lst=new ArrayList<>();
        Generater(n,m,0,0,0,0,sb,new Stack<>(),lst);
        System.err.println(lst);
    }
    static void Generater(int n,int m, int openR,int closeR,int openC,int closeC,StringBuilder sb,Stack<Character> st,List<String> lst){
        if(sb.length()==2*(n+m)){
            lst.add(sb.toString());
            return;
        }

        if(openR<n){
            sb.append("(");
            st.push('(');
            Generater(n, m, openR+1, closeR, openC, closeC, sb, st, lst);
            st.pop();
            sb.deleteCharAt(sb.length()-1);
        }
       
         if(openC<m){
            sb.append("{");
            st.push('{');
            Generater(n, m, openR+1, closeR, openC, closeC, sb, st, lst);
            st.pop();
            sb.deleteCharAt(sb.length()-1);
        }
         if(closeR<openR){
            sb.append(")");
            st.push(')');
            Generater(n, m, openR, closeR+1, openC, closeC, sb, st, lst);
            st.pop();
            sb.deleteCharAt(sb.length()-1);
        }
        if(closeC<openC){
            sb.append("}");
            st.push('}');
            Generater(n, m, openR, closeR+1, openC, closeC, sb, st, lst);
            st.pop();
            sb.deleteCharAt(sb.length()-1);
        }
    }
}
