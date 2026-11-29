
public class Search {

    public static boolean searchElement(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return true;

            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50, 20 };

        int target = 20;

        boolean result = searchElement(arr, target);

        if (result) {
            System.out.println("Element " + target + " found in Array");
        } else {
            System.out.println("Element " + target + " not found in Array");
        }

    }
}
