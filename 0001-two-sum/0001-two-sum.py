class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        l=[]
        seen={}
        for i in range(len(nums)):
            if target-nums[i] in seen:
                l=[i,seen[target-nums[i]]]
            else:
                seen[nums[i]]=i
        return l