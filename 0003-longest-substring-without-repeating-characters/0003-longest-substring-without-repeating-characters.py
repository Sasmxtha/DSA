class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        count =0
        for i in range(len(s)):
            seen=set(s[i])
            c=1
            for j in range(i+1,len(s)):
                if s[j] in seen:
                    break
                c+=1
                seen.add(s[j])

            count=max(count,c)
        return count
        