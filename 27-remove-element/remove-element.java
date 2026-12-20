class Solution {
    public int removeElement(int[] nums, int val) {
        int freq = 0;
        int len = nums.length;
        int k = 0; // tracks the position for elements != val

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == val) {
                freq++;
            } else {
                nums[k] = nums[i]; // move valid element to the front
                k++;
            }
        }
        return len - freq;
    }
}