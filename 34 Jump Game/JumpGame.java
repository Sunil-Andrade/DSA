
public class JumpGame {
    public static void main(String[] args) {
        int[] nums = { 2, 3, 1, 1, 4 };

        int reach = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i > reach) {
                break;
            }
            System.out.println(reach);
            reach = Math.max(reach, i + nums[i]);

        }

    }
}
