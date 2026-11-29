public class segragate0_1 {

    public static void zero_ones(int[] arr) {
        // int numberOfZeroes = 0;

        // for (int i : arr) {
        // if (i == 0) {
        // numberOfZeroes++;
        // }
        // }

        // for (int i = 1; i <= arr.length; i++) {
        // if (i <= numberOfZeroes) {
        // System.out.print("0 ");
        // } else {
        // System.out.print("1 ");
        // }
        // }
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            if (arr[left] == 0) {
                left++;
            } else if (arr[right] == 1) {
                right--;
            } else {
                // arr[left] is 1 and arr[right] is 0, so swap them
                arr[left] = 0;
                arr[right] = 1;
                left++;
                right--;
            }
        }

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {
        int[] arr = { 0, 1, 1, 1, 0, 1 };
        zero_ones(arr);
    }
}
