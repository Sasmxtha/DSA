
import java.util.*;

class Solution {
    int count(int[] nums, int i, int[] dp) {
        if (i >= nums.length - 1) return 0;

        if (dp[i] != -1) return dp[i];

        int min = Integer.MAX_VALUE;

        for (int j = i + 1;
             j <= Math.min(nums.length - 1, i + nums[i]); j++) {

            int steps = count(nums, j, dp);

            if (steps != Integer.MAX_VALUE) {
                min = Math.min(min, steps + 1);
            }
        }

        return dp[i] = min;
    }

    public int jump(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);

        return count(nums, 0, dp);
    }
}
