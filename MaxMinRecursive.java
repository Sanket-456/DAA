public class MaxMinRecursive {

    public static int findMax(int[] arr, int index, int currentMax) {
        if (index == arr.length) {
            return currentMax;
        }
        if (arr[index] > currentMax) {
            currentMax = arr[index];
        }
        return findMax(arr, index + 1, currentMax);
    }

    public static int findMin(int[] arr, int index, int currentMin) {
        if (index == arr.length) {
            return currentMin;
        }
        if (arr[index] < currentMin) {
            currentMin = arr[index];
        }
        return findMin(arr, index + 1, currentMin);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 56};

        int maxVal = findMax(arr, 1, arr[0]);
        int minVal = findMin(arr, 1, arr[0]);

        System.out.println("Maximum: " + maxVal);
        System.out.println("Minimum: " + minVal);
    }
}
