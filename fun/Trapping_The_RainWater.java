
public class Trapping_The_RainWater{
    public static void main(String[] args) {
        int arr[]={0,1,0,2,1,0,1,3,2,1,2,1};
        int leftmax=0;
        int rightmax=0;
        int left_p=0;
        int right_p=arr.length-1;
        int water=0;

       while(left_p<right_p){
        
        if(leftmax<rightmax){
            if (leftmax<arr[left_p]) {
                leftmax=arr[left_p];
            }
            else{
                water+=leftmax-arr[left_p];
                left_p++;
            }
        }
        else{
            if (rightmax<arr[right_p]) {
                rightmax=arr[right_p];
            }
            else{
                water+=rightmax-arr[right_p];
                right_p--;
            }
        }
       }
        System.out.println(water);
    }
}
