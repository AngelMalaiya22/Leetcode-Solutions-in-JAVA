class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];

        // 1. Left pass: product of all elements to the left of i
        int left = 1;
        for (int i = 0; i < n; i++) {
            ans[i] = left;
            left = left * nums[i];
        }

        // 2. Right pass: multiply by product of all elements to the right of i
        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            ans[i] = ans[i] * right;
            right = right * nums[i];
        }

        return ans;
    }
}