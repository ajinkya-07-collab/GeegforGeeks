
public class LeftRotateArray {

    static void leftRotate(int[] arr, int d) {
        int n = arr.length;
        d %= n; // avoid extra rotations

        for (int i = 0; i < d; i++) {
            int temp = arr[0];
            for (int j = 0; j < n - 1; j++) {
                arr[j] = arr[j + 1];
            }
            arr[n - 1] = temp;
        }

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
        int d = 2;

        leftRotate(arr, d);

    }

}
