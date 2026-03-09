package logics;
import java.util.*;
public class First_Negative_Number {
    public static void main(String[] args) {
    
        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;
        List<Integer> result = new ArrayList<>();
        Deque<Integer> dq = new LinkedList<>();

        for (int i = 0; i < arr.length; i++) {
            // If current element is negative, add to deque
            if (arr[i] < 0) {
                dq.addLast(i);
            }

            // Remove elements out of current window
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Add result after the first full window
            if (i >= k - 1) {
                if (!dq.isEmpty()) {
                    result.add(arr[dq.peekFirst()]);
                } else {
                    result.add(0);
                }
            }
        }

        System.out.println(result);
    }
}