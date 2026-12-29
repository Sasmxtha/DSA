class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> set=new HashSet<>();
        int count=0;
        int l=0;
        int r=1;
        while(r<nums.length){
            if(nums[l]==nums[r]){
                r++;continue;
            }
            l++;
            nums[l]=nums[r];
            r++;
        }
        l++;
        return l;
    }
}