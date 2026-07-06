
import java.util.ArrayList;
import java.util.Arrays;

class MergerInter {
    public static void main(String[] args) {

        int[][] arr = { { 1, 3 }, { 2, 6 }, { 5, 8 }, { 10, 12 }, { 11, 15 } };

        Arrays.sort(arr,(a,b)->Integer.compare(a[0], b[0]));

        ArrayList<int[]> answer = new ArrayList<>();

        answer.add(arr[0]);

        for (int i = 1; i < arr.length; i++) {
            int[] last = answer.get(answer.size() - 1);
            int[] current = arr[i];
            if (last[1] >= current[0]) {
                last[1] = max(current[1], last[1]);
            } else {
                answer.add(arr[i]);
            }
        }

        for (int i = 0; i < answer.size(); i++) {
            int[] interval = answer.get(i);

            System.out.println(interval[0] + " " + interval[1]);
        }

    }

    static int max(int a, int b) {
        return a > b ? a : b;
    }
}