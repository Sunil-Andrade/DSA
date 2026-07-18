
import java.util.ArrayList;

public class StrinInt {
    public static void main(String[] args) {
        String s = "PROGRAM";

        char[] m = { 'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U' };

        ArrayList<Character> list = new ArrayList<>();

        for (char c : m) {
            list.add(c);
        }

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (list.contains(s.charAt(i))) {
                count++;
            }
        }

        System.out.println(count);

    }
}
