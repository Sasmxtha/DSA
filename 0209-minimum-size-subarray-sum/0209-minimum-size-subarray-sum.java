class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0;
        int min=Integer.MAX_VALUE;
        int max=0;
        for(int i =0;i<nums.length;i++){
            max+=nums[i];
            while(max>=target){
                min=Math.min(min,i-l+1);
                max-=nums[l];l++;
            }
        }
        if(min==Integer.MAX_VALUE)return 0;
        return min;
    }
}