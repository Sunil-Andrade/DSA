import java.util.Arrays;

public class KokoEating {
    public static void main(String[] args) {
        int[] piles = { 4, 5, 7, 9 };
        int time = 4;
        int ans = 0;

        int left = 1;
        int right = Arrays.stream(piles).max().getAsInt();

        while (left <= right) {
            int mid = left + (right - left) / 2;

            System.err.println(mid);

            int hours = 0;
            for (int pile : piles) {
                hours += pile % mid == 0 ? pile / mid : pile / mid + 1;
            }

            if (hours <= time) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }

        }

        System.out.println(ans);

    }
}
