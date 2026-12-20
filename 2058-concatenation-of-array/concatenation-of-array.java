class Solution {
    public int[] getConcatenation(int[] nums) {
        int len= nums.length+nums.length;
        int ans[]= new int[len];
        int c=0, index=0;
        while(c<2)
        {
            for(int i=0; i<nums.length; i++)
            {
                ans[index++]= nums[i];
            }
            c++;
        }
        return ans;
    }
}