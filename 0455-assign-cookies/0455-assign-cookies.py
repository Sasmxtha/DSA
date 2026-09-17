class Solution(object):
    def findContentChildren(self, g, s):

        g.sort()
        s.sort()

        i = 0
        j = 0

        while j < len(g) and i < len(s):

            if s[i] >= g[j]:
                j += 1

            i += 1

        return j