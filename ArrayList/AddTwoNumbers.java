package ArrayList;

import java.util.Collections;
import java.util.Vector;

public class AddTwoNumbers {

    static Vector<Integer> addTwo(int[] arr1, int[] arr2) {
        Vector<Integer> ans = new Vector<>();

        int i = arr1.length - 1;
        int j = arr2.length - 1;
        int carry = 0;

        // Loop while either array still has digits OR a carry remains
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;

            if (i >= 0) {
                sum += arr1[i];
                i--;
            }

            if (j >= 0) {
                sum += arr2[j];
                j--;
            }

            ans.add(sum % 10); // Last digit goes into answer
            carry = sum / 10; // Tens digit becomes the new carry
        }

        Collections.reverse(ans);
        return ans;
    }

    public static void main(String[] args) {
        int[] arr1 = { 9, 5, 4, 9 }; // 9549
        int[] arr2 = { 2, 1, 4 }; // 214

        System.out.println(addTwo(arr1, arr2)); // Output: [9, 7, 6, 3]
    }
}
