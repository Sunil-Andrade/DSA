
public class Kandane {
    public static void main(String[] args) {
        int[] arr = { -5, -2, -8, -1};
        int currentSum = 0;
        int bestSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            currentSum += arr[i];
            if (currentSum > bestSum) {
                bestSum = currentSum;
            }
            if (currentSum < 0) {
                currentSum = 0;
            }
        }
        System.out.println(bestSum);
    }
}
