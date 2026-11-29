
public class MissingElement_1_n {

    public static int missingNum(int[] arr) {
        int n = arr.length + 1;
        long expectedSum = n * (n + 1) / 2;
        long actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }
        return (int) (expectedSum - actualSum);

    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 5 };
        int result = missingNum(arr);
        System.out.println(result);
    }
}
