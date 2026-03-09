import java.util.*;
public class HandlingDuplicates {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String word=sc.nextLine();

        char arr[]=word.toCharArray();
        Arrays.sort(arr);   

        boolean[] used=new boolean[arr.length];
        ArrayList<String> lst=new ArrayList<>();
                
        int count=Pemutation(arr,0,arr.length,lst,used,new StringBuilder());
        System.out.println(lst);
        System.out.println(count);
    }

    static int Pemutation(char[] arr, int index, int length, ArrayList<String> lst, boolean[] used, StringBuilder sb) {
        if(index==length){
            lst.add(sb.toString());
            return 1;
        }
        int count=0;

        for(int i=0;i<arr.length;i++){
            if(used[i]==true) continue;

            if(i>0 && arr[i]==arr[i-1] && !used[i-1]){
               continue;
            }

             sb.append(arr[i]);
                used[i]=true;
            count+=Pemutation(arr, index+1, length, lst, used, sb);
            sb.deleteCharAt(sb.length()-1);
            used[i]=false;
        }
        return count;
    }

}
