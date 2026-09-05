class Solution:
    def minimumRecolors(self, blocks: str, k: int) -> int:
        count=k
        c=0
        for i in blocks[:k]:
            if i =="W":
                c+=1
        count=min(c,count)
        for i in range(len(blocks)-k):
            if blocks[i]=="W":
                c-=1
            if blocks[i+k]=="W":
                c+=1
            count=min(count,c)
        return count

        