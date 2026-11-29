package ArrayList;

import java.util.Collections;
import java.util.Vector;

public class AddingOne {

    static Vector<Integer> addOne(int[] arr) {
        Vector<Integer> ans = new Vector<>();
        int n = arr.length;
        int carry = 1;

        // 1. Loop all the way down to index 0
        for (int i = n - 1; i >= 0; i--) {
            if (arr[i] + carry <= 9) {
                // 2. No overflow: add the digit and reset carry to 0
                ans.add(arr[i] + carry);
                carry = 0;
            } else {
                // Overflow (9 + 1 = 10): add 0 and keep carry = 1
                ans.add(0);
                carry = 1;
            }
        }

        // 3. If all digits were 9 (e.g., [9, 9, 9] ->)
        if (carry == 1) {
            ans.add(1);
        }

        Collections.reverse(ans);
        return ans;
    }

    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 9 };
        System.out.println(addOne(arr1)); // Output: [1, 3, 0]

        int[] arr2 = { 9, 9, 9 };
        System.out.println(addOne(arr2)); // Output: [1, 0, 0, 0]
    }
}
