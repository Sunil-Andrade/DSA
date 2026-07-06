
public class RotateArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
        int k = 3;

        k = k % arr.length;

        reverse(arr, 0, arr.length - 1);

        reverse(arr, 0, k - 1);

        reverse(arr, k, arr.length - 1);

        for (int e : arr) {
            System.out.println(e + "\t");
        }

    }

    static void reverse(int[] arr, int left, int right) {
        while (left <= right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

    }
}

/*
 * with help of another array
 * int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
 * int[] result = new int[arr.length];
 * int k = 3;
 * k = k % arr.length;
 * 
 * for (int i = 0; i < arr.length; i++) {
 * result[(k + i) % arr.length] = arr[i];
 * }
 * 
 * for (int e : result) {
 * System.out.print(e + "\t");
 * }
 */

/*
 * //using brute force
 * 
 * int[] arr = { 1, 2, 3, 4, 6, 7, 8 };
 * int k = 1;
 * int j = 0;
 * k = k % arr.length;
 * while (j != k) {
 * int m = arr[arr.length - 1];
 * for (int i = arr.length - 1; i > 0; i--) {
 * 
 * arr[i] = arr[i - 1];
 * }
 * arr[0] = m;
 * j++;
 * }
 * 
 * for (Object elem : arr) {
 * System.out.println(elem);
 * }
 * 
 */