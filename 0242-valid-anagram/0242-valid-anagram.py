class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s)!=len(t):
            return False
        d=True
        sd={}
        td={}
        for i in range(len(s)):
            if s[i] in sd:
                sd[s[i]]+=1
            if t[i] in td:
                td[t[i]]+=1
            if s[i] not in sd:
                sd[s[i]]=1
            if t[i] not in td:
                td[t[i]]=1
        for i in sd:
            if i in td and sd[i]==td[i]:
                continue
            d=False
            break
        return d
            

        