package CN;
import java.util.*;

class Chstuff {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the message:");
        String a = s.nextLine(); 
        int n = a.length();
        s.close();
        if (n > 8) {
            System.out.println("Invalid message length");
            return;
        }

        
        System.out.println("At transmission medium:");
        StringBuilder b = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char ch = a.charAt(i);
            System.out.println(ch);
            b.append(ch);
            if (ch == '*') {  
                System.out.println(ch);
                b.append(ch);
            }
        }

        
        System.out.println("At receiver side:");
        int k = b.length();

        for (int i = 0; i < k; i++) {
            char ch = b.charAt(i);
            if (ch == '*') {
                System.out.println(ch);
                i++; 
            } else {
                System.out.println(ch);
            }
        }

       
    }
}