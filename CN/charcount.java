package CN;

import java.util.*;

class CharCount {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = s.nextInt();
        
        int[] a = new int[n];
        int sum = 0;
        
        System.out.println("Enter your numbers: ");
        for (int i = 0; i < n; i++) {
            a[i] = s.nextInt();
            sum += a[i]; 
        }

       /* if (sum != n) {
            System.out.println("Error: The sum of elements should be equal to " + n);
            return;
        }*/
        

        int i = 0, frameNumber = 1;
        while (i < n) {
            int k = a[i];
            System.out.println("Frame " + frameNumber + ":");
            for (int j = 0; j < k && (i + j) < n; j++) {
                System.out.println(a[i + j]);
            }
            i += k; 
            frameNumber++;
        }
        s.close();
       
    }
}
