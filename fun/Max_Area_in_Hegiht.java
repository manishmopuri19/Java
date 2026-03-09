public class Max_Area_in_Hegiht {
    public static void main(String[] args) {
        int height[]={1,8,6,2,5,4,8,3,7};
        int left=0;
        int right=height.length-1;
        int max=0;
        while(left<right){
            int width=right-left;
            int minHeight = Math.min(height[left], height[right]);
            int area=minHeight*width;
            max=Math.max(max, area);
            
            if(height[left]<=height[right]){
                left++;
            }else{
                right--;
            }
        }
        System.out.println(max);
    }
}
