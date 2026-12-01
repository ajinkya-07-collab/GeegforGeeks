package SortingAlgorithms;

//Selection Sort is a sorting algorithm that repeatedly finds the smallest element from the unsorted part of an array and places it at the beginning.

public class SelectionSort {

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length - 1; j++) {
                if (arr[minIndex] > arr[j]) {
                    minIndex = j;
                }
            }
            // swap
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = { 5, 3, 8, 2, 1 };
        selectionSort(arr);
        for (int num : arr) {
            System.out.print(num + "\t");
        }
    }

}
