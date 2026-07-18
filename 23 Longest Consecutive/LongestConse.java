
import java.util.HashSet;

public class LongestConse {
    public static void main(String[] args) {
        int[] arr = { 100, 4, 200, 1, 3, 2 };
        HashSet<Integer> hashSet = new HashSet<>();

        int longest = 0;

        for (int i = 0; i < arr.length; i++) {
            hashSet.add(arr[i]);
        }

        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            int prev = arr[i] - 1;
            if (!hashSet.contains(prev)) {
                int current = arr[i];

                while (hashSet.contains(current)) {
                    count++;
                    current++;
                }
            }
            if (count > longest) {
                longest = count;
            }
        }

        System.out.println(longest);
    }
}
