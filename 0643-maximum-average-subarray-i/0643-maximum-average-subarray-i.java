class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int max=0;
        for(int i=0;i<k;i++){
            max+=nums[i];
        }
        int curr=max;
        for(int i=k;i<nums.length;i++){
            curr=curr-nums[i-k]+nums[i];
            max=Math.max(max,curr);
        }
        return(double) max/k;
    }
}