
public class CmnPrefix {
    public static void main(String[] args) {
        String[] arr = { "flower", "flow", "flight" };
        String smallest;

        smallest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (smallest.length() > arr[i].length()) {
                smallest = arr[i];
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < smallest.length(); i++) {
            boolean same = true;
            for (int j = 0; j < arr.length; j++) {
                if (arr[j].charAt(i) != smallest.charAt(i)) {
                    same = false;
                    break;
                }
            }
            if (same)
                sb.append(smallest.charAt(i));
            else
                break;
        }

        System.out.println(sb);

    }
}
