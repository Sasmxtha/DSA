
class Solution {
    public int trap(int[] height) {
        int ans = 0;
        int i = 0;

        while (i < height.length - 1) {
            int j = i + 1;
            int count = 0;

            while (j < height.length && height[i] > height[j]) {
                count += height[i] - height[j];
                j++;
            }

            if (j < height.length) {
                ans += count;
                i = j;
            } else {
                // No bar as tall as height[i].
                // Find the tallest bar to the right.
                int max = i + 1;

                for (int k = i + 2; k < height.length; k++) {
                    if (height[k] > height[max]) {
                        max = k;
                    }
                }

                // Recalculate water using the shorter boundary.
                for (int k = i + 1; k < max; k++) {
                    ans += Math.max(0, height[max] - height[k]);
                }

                i = max;
            }
        }

        return ans;
    }
}
