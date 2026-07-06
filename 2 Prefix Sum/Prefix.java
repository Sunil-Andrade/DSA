
public class Prefix {
    public static void main(String[] args) {
        int[] arr = { 3, 2, 7, 4, 1 };
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        int sum = 0;
        int left = 1;
        int right = 3;

        if (left == 0) {
            sum = prefix[right];
        } else {
            sum = prefix[right] - prefix[left - 1];
        }
        System.out.println(sum);
    }
}
