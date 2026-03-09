import java.util.*;

class Number_permutaion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        int[] arr=new int[n];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        boolean[] used=new boolean[n];
        ArrayList<Integer> lst=new ArrayList<>();
        Permutations(arr,0,arr.length,lst,used);
    }

    static void Permutations(int[] arr, int index, int length, ArrayList<Integer> lst,boolean[] used) {
        if(index==length){
            System.out.println(lst);
            return;
        }

        for(int i=0;i<arr.length;i++){
            if(used[i]==true) continue;

            lst.add(arr[i]);
            used[i]=true;

            Permutations(arr, index+1, length, lst, used);
            lst.remove(lst.size()-1);
            used[i]=false;
        }
    }
}
