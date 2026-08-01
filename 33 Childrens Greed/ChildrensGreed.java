import java.util.Arrays;

class ChildrensGreed {
    public static void main(String[] args) {

        // his greed
        int[] g = { 1, 2, 3 };

        // cookies size
        int[] s = { 1, 1, 6 };

        Arrays.sort(g);
        Arrays.sort(s);

        int child = 0;
        int cookie = 0;
        int count = 0;

        while (cookie < s.length && child < g.length) {
            if (g[child] <= s[cookie]) {
                child++;
                cookie++;
                count++;
            } else {
                cookie++;
            }
        }

        System.out.println(count);

    }
}