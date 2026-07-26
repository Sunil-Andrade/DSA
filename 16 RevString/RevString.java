
public class RevString {
    public static void main(String[] args) {
        String word = " Hello World ";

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

/*
 * class Solution {
 * public String reverseWords(String s) {
 * int start = s.length() - 1;
 * int end = s.length() - 1;
 * 
 * StringBuilder sb = new StringBuilder();
 * 
 * while (start >= 0) {
 * while (start >= 0 && s.charAt(start) != ' ') {
 * start--;
 * }
 * 
 * if (start+1 == 0) {
 * for (int i = start + 1; i <= end; i++) {
 * if(s.charAt(i)!=' ')
 * sb.append(s.charAt(i));
 * }
 * } else {
 * for (int i = start + 1; i <= end; i++) {
 * if(s.charAt(i)!=' ')
 * sb.append(s.charAt(i));
 * }
 * sb.append(' ');
 * }
 * 
 * start--;
 * end = start;
 * 
 * }
 * return sb.toString();
 * }
 * }
 */