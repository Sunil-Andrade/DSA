
public class MaximunSum {
    public static void main(String[] args) {
        int[] arr = { 2, 1, 5, 1, 3, 2 };
        int k = 3;

        int start = 0;
        int end = k;

        int maximum = 0;
        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }
        System.out.println("Sum " + sum);
        maximum = sum;

        start++;
        while (end < arr.length) {
            sum -= arr[start - 1];

            sum += arr[end];
            System.out.println("Sum " + sum);
            start++;
            end++;
            if (sum > maximum) {
                maximum = sum;
            }
            System.out.println("Maximum " + maximum);
        }

        System.out.println(maximum);
    }
}
