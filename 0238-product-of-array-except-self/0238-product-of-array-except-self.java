class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod=1;
        int flag=0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i]==0){flag++;}
            else prod*=nums[i];
        }
        if(flag>1)prod=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0)nums[i]=prod;
            else if(flag==1)nums[i]=0;
            else nums[i]=prod/nums[i];
        }
        return nums;
    }
}