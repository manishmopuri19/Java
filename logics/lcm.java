package logics;

import java.util.*;
class Main{
  public static void main(String args[]){
    Scanner s=new Scanner(System.in);
    int n=s.nextInt();
    int m=s.nextInt();
    int A[]=new int[n+m+m];
  //  int B[]=new int[m];
    for(int i=0;i<A.length;i++){
      A[i]=s.nextInt();
    }Arrays.sort(A);
   // int st=A.length-();
    for(int i=m;i<A.length;i++){
      System.out.print(A[i]+" ");
    }
  }
}