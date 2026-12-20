class Solution 
{
    public double extremumRatioSum(int[] nums) 
    {
        double sum= 0.0;
        int n= nums.length;
        for(int i=0; i<n; i++)
        {
            int mx= nums[i];
            int mn= nums[i];
            for(int j=i; j<n; j++)
            {
                mx = Math.max(mx, nums[j]);
                mn= Math.min(mn, nums[j]);
                sum+= (double) mx/mn;
            }
        }
        return sum;
    }
}