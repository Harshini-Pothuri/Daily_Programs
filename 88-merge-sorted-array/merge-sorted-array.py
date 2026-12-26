class Solution:
    def merge(self, nums1: List[int], m: int, nums2: List[int], n: int) -> None:
        """
        Do not return anything, modify nums1 in-place instead.
        """
        s=[]
        for i in range(m):
            s.append(nums1[i])
        for i in nums2:
            s.append(i)
        s.sort()
        nums1[:]=s

        