class Solution:
    def firstUniqChar(self, s: str) -> int:
        seen=""
        for i in range(len(s)):
            a=True
            if s[i] in seen:
                continue
            seen+=s[i]
            for j in range(i+1,len(s)):
                if s[i]==s[j]:
                    a=False
                    break
            if a:
                return i
        return -1
            
        