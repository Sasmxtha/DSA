class Solution:
    def nextPermutation(self, nums: List[int]) -> None:

        prev = nums[len(nums) - 1]

        for i in range(len(nums) - 2, -1, -1):

            # Find pivot
            if prev > nums[i]:

                # Find the rightmost element greater than pivot
                j = len(nums) - 1

                while nums[j] <= nums[i]:
                    j -= 1

                # Swap pivot and successor
                nums[i], nums[j] = nums[j], nums[i]

                # Reverse suffix
                left = i + 1
                right = len(nums) - 1

                while left < right:
                    nums[left], nums[right] = nums[right], nums[left]
                    left += 1
                    right -= 1

                return

            prev = nums[i]

  
        nums.reverse()