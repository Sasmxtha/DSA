class Solution:
    def find(self,n,nums):
        l=set()
        for i in nums:
            if i in n and i not in l:
                l.add(i)
        return list(l)
    def intersection(self, nums1: List[int], nums2: List[int]) -> List[int]:
        if len(nums1)>len(nums2):
            return self.find(set(nums1),nums2)
        else:
            return self.find(set(nums2),nums1)
        