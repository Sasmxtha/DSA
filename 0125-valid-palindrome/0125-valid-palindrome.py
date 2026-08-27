class Solution:
    def isPalindrome(self, s: str) -> bool:
        f=""
        r=""
        for i in s:
            if i.isalnum():
                f+=i.lower()
                r=i.lower()+r
        return f==r
        