public class SumWithSteps {

    public static int[] sumWithSteps(int[] Arr) {
        int n = Arr.length;
        int step = 0;

        step += 1;

        int total = 0;
        step += 1;

        for (int i = 0; i < n; i++) {
            step += 1;

            total = total + Arr[i];
            step += 2;
        }

        step += 1;
        step += 1;

        // Return both total and step count in an array
        return new int[]{total, step};
    }

    public static void main(String[] args) {
        int[] A = {5, 2, 9, 1, 7};
        int[] result = sumWithSteps(A);

        int sum = result[0];
        int steps = result[1];

        System.out.println("Sum: " + sum);
        System.out.println("Step count: " + steps);
    }
}
