
public class ContainerMostWater {
    public static void main(String[] args) {
        int[] arr = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };

        int left = 0;
        int right = arr.length - 1;
        int maxWater = 0;

        while (left < right) {
            int area = Math.min(arr[left], arr[right]) * (right - left);

            if (area > maxWater) {
                maxWater = area;
            }

            if (arr[left] > arr[right]) {
                right--;
            } else {
                left++;
            }
        }

        System.out.println(maxWater);
    }
}
