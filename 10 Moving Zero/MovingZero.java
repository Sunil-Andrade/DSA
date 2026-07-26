
class MovingZero {
    public static void main(String[] args) {
        int[] nums = { 0, 1, 0, 3, 12 };

        int read = 0;
        int write = 0;

        while (read < nums.length) {
            if (nums[read] != 0) {
                nums[write] = nums[read];
                write++;
            }
            read++;
        }

        for (int i = write; i < nums.length; i++) {
            nums[i] = 0;
        }

        for (int elem : nums) {
            System.out.println(elem);
        }

    }

}