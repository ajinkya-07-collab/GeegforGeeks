
public class RightRotateArray {

    static void rightRotate(int[] arr, int d) {
        int n = arr.length;
        d %= n; // avoid extra rotations

        for (int i = 0; i < d; i++) {
            int temp = arr[n - 1];
            for (int j = n - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }
            arr[0] = temp;
        }

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
        int d = 2;

        rightRotate(arr, d);

    }

}
