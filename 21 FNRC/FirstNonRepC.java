
import java.util.HashMap;

public class FirstNonRepC {
    public static void main(String[] args) {
        String s = "leetcode";

        HashMap<Character, Integer> hm = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            hm.put(c, hm.getOrDefault(c, 0) + 1);

        }

        for (int i = 0; i < s.length(); i++) {
            if (hm.get(s.charAt(i)) == 1) {
                System.out.println(s.charAt(i));
                break;
            }
        }
    }
}
