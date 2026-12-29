class Solution {
    public int maxSubArray(int[] nums) {
        int i=0;
        int j=1;
        int max=nums[0],curr=nums[0];
        boolean joint=true;
        for (int k=1;k<nums.length;k++){
            curr=Math.max(nums[k],curr+nums[k]);
            max=Math.max(curr,max);
        }
        return max;
    }
}