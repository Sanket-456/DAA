public class MaxMinNonRecursive {

    public static int[] findMaxMin(int[] arr) {
        int maximum = arr[0];
        int minimum = arr[0];

        for (int num : arr) {
            if (num > maximum) {
                maximum = num;
            }
            if (num < minimum) {
                minimum = num;
            }
        }

        return new int[]{maximum, minimum};
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 56};

        int[] result = findMaxMin(arr);
        int maxVal = result[0];
        int minVal = result[1];

        System.out.println("Maximum: " + maxVal);
        System.out.println("Minimum: " + minVal);
    }
}
