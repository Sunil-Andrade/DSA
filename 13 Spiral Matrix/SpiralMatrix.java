
import java.util.ArrayList;

public class SpiralMatrix {
    public static void main(String[] args) {
        int[][] matrix = { { 1, 2, 3, 4 } };

        ArrayList<Integer> arr = new ArrayList<>();

        int left = 0;
        int right = matrix[0].length - 1;
        int top = 0;
        int bottom = matrix.length - 1;
        prr(arr, right, left, top, bottom);

        while (left <= right && top <= bottom) {
            for (int i = left; i <= right; i++) {
                arr.add(matrix[top][i]);
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                arr.add(matrix[i][right]);
            }
            right--;

            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    arr.add(matrix[bottom][i]);
                }
                bottom--;
            }

            prr(arr, right, left, top, bottom);

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    arr.add(matrix[i][left]);
                }
                left++;
            }

            prr(arr, right, left, top, bottom);

        }

    }

    static void prr(ArrayList<Integer> arr, int right, int left, int top, int bottom) {
        for (int i = 0; i < arr.size(); i++) {
            System.out.print(arr.get(i) + "\t");
        }
        System.err.println("RIGHT " + right + " LEFT " + left + " TOP " + top + " BOTTOM " + bottom);
        System.err.println("------------------------------------------------------------");
    }
}
