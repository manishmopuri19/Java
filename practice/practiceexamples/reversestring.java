//reversing the string by using charArray

import java.util.Scanner;
public class reversestring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the word");
        String word=sc.nextLine();
        char[] charArray = word.toCharArray();
        int left = 0, right = charArray.length - 1;
        while (left<right) {
            char temp=charArray[left];
            charArray[left]=charArray[right];
            charArray[right]=temp;
            left++;
            right--;
        }
        String word2=new String(charArray);
        System.out.println(word2);
        
        sc.close();
    }
}
