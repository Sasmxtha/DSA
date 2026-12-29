class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> set=new HashSet<>();
        int count=0;
        int l=0;
        for(int i=0;i<nums.length;i++){
            if(!set.contains(nums[i])){
                
                set.add(nums[i]);
                nums[l]=nums[i];
                l++;
                
                
            }
        }
        return l;
    }
}