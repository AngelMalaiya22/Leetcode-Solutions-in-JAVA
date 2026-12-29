import java.util.HashSet;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> window = new HashSet<>();
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            // If window size exceeds k, shrink it from the left
            if (right - left > k) {
                window.remove(nums[left]);
                left++;
            }

            // If nums[right] is already in the window, we found a duplicate within distance k
            if (window.contains(nums[right])) {
                return true;
            }

            // Add the current element to the window
            window.add(nums[right]);
        }

        return false;
    }
}