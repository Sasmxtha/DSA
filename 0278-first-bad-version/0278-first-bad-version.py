# The isBadVersion API is already defined for you.
# def isBadVersion(version: int) -> bool:

class Solution:
    def sup(self,l,r):
        n=(r+l)//2

        if isBadVersion(n)==False and isBadVersion(n+1)==True:
            return n+1
        if isBadVersion(n)==True and isBadVersion(n-1)==False:
            return n
        elif isBadVersion(n)==False:
            return self.sup(n+1,r)
        else:
            return self.sup(l,n-1)
        
    def firstBadVersion(self, n: int) -> int:
        return self.sup(0,n)