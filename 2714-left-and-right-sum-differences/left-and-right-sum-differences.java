class Solution {
    public int[] leftRightDifference(int[] nums) {
        int leftSum=0,rightSum=0;
        int arr[]=new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            rightSum+=nums[i];
        }
        for(int i=0;i<nums.length;i++)
        {
            rightSum-=nums[i];
            arr[i]=Math.abs(leftSum-rightSum);
            leftSum+=nums[i];
        }
        return arr;
    }
}