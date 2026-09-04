class Solution:
    def containsNearbyDuplicate(self, nums: List[int], k: int) -> bool:
        d={}
        for i in range(len(nums)):
            if nums[i] in d:
                l=d[nums[i]]
                for j in l:
                    if abs(j-i) <= k:
                        return True
                d[nums[i]].append(i)
            else:
                d[nums[i]]=[i]
        return False
        