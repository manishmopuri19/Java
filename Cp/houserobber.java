

public class houserobber {
    public static void main(String[] args) {
        int nums[] = {2,1,3,2};

        // int prev1 = 0; // max loot till previous house
        // int prev2 = 0; // max loot till house before that

        // for (int num : nums) {
        //     int temp = prev1;
        //     prev1 = Math.max(prev1, prev2 + num);
        //     prev2 = temp;
        // }

        // System.out.println(prev1);

        int prev1=0;
        int prev2=0;
        for(int num:nums){
            int temp=prev1;
            prev1=Math.max(prev1,prev2+num);
            prev2=temp;
        }
        System.out.print(prev1);
    }
}