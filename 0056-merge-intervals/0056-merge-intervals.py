class Solution:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        intervals.sort()

        ans = [intervals[0]]

        for current in intervals[1:]:
            if current[0] <= ans[-1][1]:
                ans[-1][1] = max(ans[-1][1], current[1])
            else:
                ans.append(current)

        return ans