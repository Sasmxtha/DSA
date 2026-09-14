# Definition for singly-linked list.
# class ListNode(object):
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution(object):
    def removeElements(self, head, val):
        p=None
        curr=head
        while curr!=None:
            if curr.val==val:
                if curr==head:
                    head=head.next
                    curr=head
                else:
                    p.next=curr.next
                    curr=curr.next
            else:
                p=curr
                curr=curr.next
        return head
        