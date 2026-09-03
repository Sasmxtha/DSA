class Solution:
    def findMaxAverage(self, nums: List[int], k: int) -> float:
        m = sum(nums[:k])
        current=m
        for i in range(len(nums) - k):
            current = current - nums[i] + nums[i+k]
            m = max(m, current)

        return m / k
        