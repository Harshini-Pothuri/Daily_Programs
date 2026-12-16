class Solution {
    public int matrixSum(int[][] nums) {
        int s=0;
        for (int[] row : nums) {
            Arrays.sort(row);
        }
        for(int j=0;j<nums[0].length;j++)
        {
            int col_max=nums[0][j];
            for(int i=0;i<nums.length;i++)
            {
                if(nums[i][j]>=col_max)
                col_max=nums[i][j];
            }
            s+=col_max;
        }
        return s;
    }
}