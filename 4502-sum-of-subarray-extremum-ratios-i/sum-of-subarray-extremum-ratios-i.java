class Solution {
    public double extremumRatioSum(int[] nums) {
        int n=nums.length;
        double s=0.0;
        for (int i=0;i<n;i++) {
            int max=nums[i], min = nums[i];
            for (int j=i;j<n;j++) 
            {
                if (nums[j]>max) max=nums[j];
                if (nums[j]<min) min=nums[j];
                s+=(double)max / min;
            }
        }
        return s;
    }
}