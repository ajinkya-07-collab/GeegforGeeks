
public class SecondMax {

    public static void main(String[] args) {
        int[] arr = { 4, 10, 10, 6, 3, 8 };
        int largest = Integer.MIN_VALUE;
        int secondlargest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                secondlargest = largest; // save old largest first
                largest = num;
            } else if (num > secondlargest && num != largest) {
                secondlargest = num;
            }
        }
        System.out.println(largest);
        System.out.println(secondlargest);
    }

}
