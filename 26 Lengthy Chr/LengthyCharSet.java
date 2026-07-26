
import java.util.HashSet;

public class LengthyCharSet {
    public static void main(String[] args) {
        String s = "abcabcbb";
        HashSet<Character> hs = new HashSet<>();

        int left = 0;
        int right = 0;

        char[] arr = s.toCharArray();

        int max = 0;

        while (right < arr.length) {

            while (right < arr.length && hs.contains(arr[right])) {
                hs.remove(arr[left]);
                left++;
            }

            hs.add(arr[right]);
            max = Math.max(max, hs.size());
            right++;

        }

        System.out.println(max);
    }
}
