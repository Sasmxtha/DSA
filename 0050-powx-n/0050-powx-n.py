class Solution(object):
    def myPow(self, x, n):

        if n < 0:
            return self.myPow(1/x, -n)

        if n == 0:
            return 1

        half = self.myPow(x, n // 2)

        if n % 2 == 0:
            return half * half
        else:
            return x * half * half