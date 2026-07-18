
public class ValidAnagram {
    public static void main(String[] args) {
        String a = "listen";
        String b = "silent";

        int[] freq = new int[256];

        for (int i = 0; i < a.length(); i++) {
            freq[a.charAt(i)] += 1;
        }

        for (int i = 0; i < b.length(); i++) {
            freq[a.charAt(i)] -= 1;
        }

        boolean an = true;

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] != 0) {
                an = false;
                break;
            }
        }

        if (an)
            System.out.println("Ana");
        else
            System.out.println("Not Ana");

    }

}
