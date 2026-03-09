package logics;

import java.util.Scanner;
class ZigzagPattern {
    public static void main(String[] args) {
      //  Scanner sc=new Scanner();
      String word="paypal";
      boolean goingDown=false;
      StringBuilder[] ar=new StringBuilder[3];
      for (int i = 0; i < ar.length; i++) {
            ar[i] = new StringBuilder();
        }
      int ind=0;
      for(int i=0;i<word.length();i++){
         ar[ind].append(word.charAt(i));
     if(ind==0){
        goingDown=true;
     }
     else if(ind==ar.length-1){
        goingDown=false;
     }
     if(goingDown){
        ind++;
     }
     else{
        ind--;
     }
      }
      
      for(int i=0;i<ar.length;i++){
        System.out.println(ar[i].toString());
      }
    }
}
