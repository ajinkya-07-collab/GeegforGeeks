package SortingAlgorithms;

//algorithm to to sort array -- compare relative adjacent element for n passes : outer loop is pass
//Bubble Sort is a simple sorting algorithm that arranges elements in ascending or descending order by repeatedly comparing two adjacent elements and swapping them if they are in the wrong order.
public class BubbleSort {

    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }
            // If no swapping happened, array is sorted
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = { 1, 6, 3, 9, 2, 0 };
        bubbleSort(arr);

        System.out.print("Sorted Array: ");

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
