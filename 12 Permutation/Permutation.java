/*
 1 Scan from the right and find the pivot (arr[i] < arr[i+1]).
 2 If no pivot exists:
   The whole array is decreasing.
    Reverse the entire array.
3  Otherwise:
  * Scan from the right.
  * Find the first number greater than the pivot.
  * Swap them.
4 Reverse everything to the right of the pivot.
*/

public class Permutation {
    public static void main(String[] args) {
        int[] r = { 1, 4, 3, 2 };

        findPivot(r);

        p(r);

    }

    static void p(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + "\t");
        }
        System.err.println();
    }

    static void findPivot(int arr[]) {
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] < arr[i + 1]) {
                nextPivot(arr, i);
                reverse(arr, i + 1, arr.length - 1);
                p(arr);
                return;
            }
        }

    }

    static void nextPivot(int arr[], int pivot) {
        for (int i = arr.length - 1; i > pivot; i--) {
            if (arr[pivot] < arr[i]) {
                swap(arr, i, pivot);
                break;
            }
        }
    }

    static void swap(int[] arr, int left, int right) {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }

    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

}
