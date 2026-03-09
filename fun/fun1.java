//more repeating elements in the array
class fun1 {
    public static void main(String[] args) {
        int[] arr={1,1,1,2,2,1,2,2,2,3,3,3,3,3,3};
            
           // boolean found=false;
            int count=0;
            int maxcount=0;
           // int n=arr.length;
        int num=0;
            
        for(int i=0;i<arr.length;i++){
            count=0;
                for(int j=0;j<arr.length;j++){
                    if(arr[i]==arr[j]){
                        count++;
                    }
                }
                if(count>maxcount){
                    maxcount=count;
                    num=arr[i];
                }
        }
        System.out.println(num+" "+maxcount);
    }
        
}

