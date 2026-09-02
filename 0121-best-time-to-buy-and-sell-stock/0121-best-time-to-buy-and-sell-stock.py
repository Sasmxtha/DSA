class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        index=len(prices)-1
        ma=prices[index]
        m=0
        while index>0:
            index-=1
            if prices[index]>=ma:
                ma=prices[index]
            else:
                m=max(m,ma-prices[index])
        return m
        