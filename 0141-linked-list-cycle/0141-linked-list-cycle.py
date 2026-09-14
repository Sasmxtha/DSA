# Definition for singly-linked list.
# class ListNode(object):
#     def __init__(self, x):
#         self.val = x
#         self.next = None

class Solution(object):
    def hasCycle(self, head):
        seen=set()
        while head not in seen:
            if head==None:
                return False
            seen.add(head)
            head=head.next
        return True
        