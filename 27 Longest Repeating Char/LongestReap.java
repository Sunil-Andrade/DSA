
import java.util.HashMap;

public class LongestReap {
    public static void main(String[] args) {
        String s = "ABC";
        int k = 1;

        HashMap<Character, Integer> hashMap = new HashMap<>();

        int left = 0;
        int right = 0;
        int maxFreq = 0;
        int answer = 0;

        while (right < s.length()) {
            hashMap.put(s.charAt(right), hashMap.getOrDefault(s.charAt(right), 0) + 1);

            if (maxFreq < hashMap.get(s.charAt(right))) {
                maxFreq = hashMap.get(s.charAt(right));
            }

            if ((right - left + 1) - maxFreq > k) {

                hashMap.put(s.charAt(left), hashMap.get(s.charAt(left)) - 1);
                left++;
            }

            answer = Math.max(answer, right - left + 1);

            right++;

        }

        System.out.println(answer);

    }
}
