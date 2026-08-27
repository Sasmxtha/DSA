class Solution:
    def isValid(self, s: str) -> bool:
        stack=[]
        ans=True
        dic={"(":")","{":"}","[":"]"}
        for i in s:
            if i in "({[":
                stack.append(i)
            else:
                if len(stack)<=0:
                    ans=False
                elif dic[stack[-1]]==i:
                    stack.pop()
                else:
                    ans=False
        
        return ans and len(stack)==0

        