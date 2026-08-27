class Solution:
    def longestCommonPrefix(self, strs: List[str]) -> str:
        m=len(strs[0])
        for i in strs:
            if m>len(i):
                m=len(i)
        sub=""
        i=0
        while i<m:
            d=sub
            d+=strs[0][i]
            b=False
            for j in strs:
                if not j.startswith(d):
                    b=True
                    break
            
            if b:
                break
            sub=d
            i+=1
        return sub
            


        