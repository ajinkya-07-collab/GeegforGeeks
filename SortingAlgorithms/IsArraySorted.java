package SortingAlgorithms;

public class IsArraySorted {

    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        boolean result = isSorted(arr);
        if (result == true) {
            System.out.println("Array is Sorted!");
        } else {
            System.out.println("Array is not sorted!!");
        }
    }
}
