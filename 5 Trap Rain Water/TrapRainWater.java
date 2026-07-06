
public class TrapRainWater {
    public static void main(String[] args) {
        int[] height = { 1, 3, 1, 2 };
        int[] leftMax = new int[height.length];
        int[] rightMax = new int[height.length];
        int arrSize = height.length;

        leftMax[0] = height[0];
        rightMax[arrSize - 1] = height[arrSize - 1];

        for (int i = 1; i < height.length; i++) {
            leftMax[i] = max(leftMax[i - 1], height[i]);
        }
        // [0,1,2,3]
        // 4
        //
        // rightmax
        for (int i = arrSize - 2; i >= 0; i--) {
            rightMax[i] = max(rightMax[i + 1], height[i]);
        }

        // totalWater
        int[] waterAtIndex = new int[arrSize];
        int totalWater = 0;

        for (int i = 0; i < arrSize; i++) {
            waterAtIndex[i] = min(leftMax[i], rightMax[i]) - height[i];
            totalWater += waterAtIndex[i];
        }

        System.out.println(totalWater);

    }

    static int max(int a, int b) {
        return a > b ? a : b;
    }

    static int min(int a, int b) {
        return a < b ? a : b;
    }
}


/*
class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int water = 0;

        int left = 0;
        int right = n - 1;

        int area = 0;

        while (left < right) {
            int width = right - left;

            area = min(height[left], height[right]) * width;

            if (area > water) {
                water = area;
            }

            if (height[left] < height[right]) {
                left++;
            } else if(height[left] == height[right]) {
                right--;
                left++;
            }else{
                right--;
            }

            

        }

        return water;
    }

    static int min(int a, int b) {
        return a < b ? a : b;
    }
} */