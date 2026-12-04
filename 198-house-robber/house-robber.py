class Solution(object):
    def rob(self, nums):
        prev,curr=0,0
        for c in nums:
            prev , curr = curr , max(curr,prev+c)
        return curr