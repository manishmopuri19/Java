/*1. Find the Longest Substring Without Repeating Characters
Write a function that takes a string as input and returns the length of the longest substring without repeating characters.*/

import java.util.Scanner;
public class finding {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string");
        String word=sc.nextLine();
        System.out.println();
        String new_word="";
         String temp="";

        for(int i=0;i<word.length()-1;i++){
            char ch1=word.charAt(i);
            temp=""+ch1;
            for(int j=i+1;j<word.length();j++){
                char ch2=word.charAt(j);
                if(temp.contains(ch2)){
                    new_word=new_word+ch1;
                }
                else{
                    break;
                }

            }

        }

        System.out.println(temp);
    }
}
