class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        if (k == 0) return;

        // 1. Copy the last k elements into arr
        int[] arr = new int[k];
        for (int i = 0; i < k; i++) {
            arr[i] = nums[n - k + i];
        }

        // 2. Shift the first (n - k) elements to the right
        for (int i = n - k - 1; i >= 0; i--) {
            nums[i + k] = nums[i];
        }

        // 3. Copy arr back to the front of nums
        for (int i = 0; i < k; i++) {
            nums[i] = arr[i];
        }
    }
}