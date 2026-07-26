
public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = { 2, 4, 5, 6, 9 };
        // 0 1 2 3 4
        int target = 3;
        int left = 0;
        int right = arr.length - 1;

        int index = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                index = mid;
                break;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
            if (right < left) {
                System.out.println("Search insertion " + left);
            }
        }

        System.out.println(index);
    }
}
