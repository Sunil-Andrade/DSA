
import java.util.ArrayList;
import java.util.Arrays;

public class ThreeSum {
    public static void main(String[] args) {
        int[] arr = { 0, 1, 2, 3 };
        ArrayList<Integer> arrayList = new ArrayList<>();
        int sum = 4;

        Arrays.sort(arr);

        for (int i = 0; i < arr.length; i++) {

            int left = i + 1;
            int right = arr.length - 1;
            while (left < right) {
                int needed = sum - arr[i];
                if (arr[left] + arr[right] == needed) {
                    arrayList.add(arr[left]);
                    arrayList.add(arr[right]);
                    arrayList.add(arr[i]);
                    left++;
                    right--;
                }

                if (arr[left] + arr[right] > needed) {
                    right--;
                } else {
                    left++;
                }
            }

        }

        for (int i = 0; i < arrayList.size(); i++) {
            System.out.println(arrayList.get(i));
        }
    }
}