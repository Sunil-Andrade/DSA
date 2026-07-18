
public class Palindrome {
    public static void main(String[] args) {
        String word = "madam";

        int start = 0;
        int end = word.length() - 1;

        boolean palinDrome = true;

        while (start < end) {
            if (word.charAt(start) != word.charAt(end)) {
                palinDrome = false;
                return;
            }
            start++;
            end--;
        }

        if (palinDrome) {
            System.out.println("Palindrome");
        }
    }
}
