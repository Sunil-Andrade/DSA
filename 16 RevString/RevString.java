
public class RevString {
    public static void main(String[] args) {
        String word = "Hello";

        int end = word.length() - 1;

        String rev = "";

        int start = end;

        while (start >= 0 && word.charAt(start) != ' ') {
            if (start == 0) {
                rev += word.charAt(start);
                break;
            }
            while (word.charAt(start) != ' ' && start > 0) {
                start--;
            }

            if (start == 0 && word.charAt(start + 1) != ' ') {
                for (int i = start; i <= end; i++) {
                    rev += word.charAt(i);
                }
            } else {
                for (int i = start + 1; i <= end; i++) {
                    rev += word.charAt(i);
                }
            }

            rev += " ";
            end = start - 1;
            start--;
        }

        System.out.println(rev);
    }
}
