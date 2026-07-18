import java.util.HashMap;

public class FreqString {
    public static void main(String[] args) {

        HashMap<Character, Integer> hm = new HashMap<>();

        String word = "PROGRAMMING";

        for (int i = 0; i < word.length(); i++) {
            hm.put(word.charAt(i), hm.getOrDefault(word.charAt(i), 0) + 1);
        }

        for (Character key : hm.keySet()) {
            System.out.println("Char " + key + " is repeated " + hm.get(key));
        }
    }
}
