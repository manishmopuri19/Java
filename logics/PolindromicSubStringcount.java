package logics;

import java.util.*;
class PolindromicSubStringcount{
  static void Manacher(String s){
    String a=change(s);
    int len=a.length();
    int[] p=new int[len];
    int count=0;
    for(int i=1;i<len-1;i++){

        while(a.charAt(i+(p[i]+1))==a.charAt(i-(p[i]+1))){
            p[i]++;
        }
        count+=(p[i]+1)/2;
    }
      System.out.println(count);
    }
  static String change(String a){
    StringBuilder sb=new StringBuilder("^");
    int l=a.length();
    for(int i=0;i<l;i++){
      sb.append("#"+a.charAt(i));
    }
    sb.append("#$");
    return sb.toString();
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    Manacher(s);
  }
}