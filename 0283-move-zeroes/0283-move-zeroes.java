class Solution {
    public void moveZeroes(int[] nums) {
        int l = nums.length - 1;

        while(l >= 0 && nums[l] == 0){
            l--;
        }

        int r = 0;

        while(r <= l){
            if(nums[r] == 0){
                int i = r;

                while(i < l){
                    int temp = nums[i];
                    nums[i] = nums[i+1];
                    nums[i+1] = temp;
                    i++;
                }

                l--;
            }
            else{
                r++;
            }
        }
    }
}