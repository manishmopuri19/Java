package Cp;

import java.util.Scanner;

public class LineCount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        // String str=sc.nextLine();
        StringBuilder sb=new StringBuilder();
        int count=0;

        while(sc.hasNext()){
            sb.append(sc.nextLine()).append("\n");
            count++;
        }

        System.out.println(count);
    }
}