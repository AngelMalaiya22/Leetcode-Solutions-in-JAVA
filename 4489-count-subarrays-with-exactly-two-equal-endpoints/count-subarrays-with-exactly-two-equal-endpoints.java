import java.util.HashMap;
import java.util.Map;

class Solution {
    public int countSubarrays(int[] nums) {
        Map<Integer, Integer> lastSeen = new HashMap<>();
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            int val = nums[i];
            if (lastSeen.containsKey(val)) {
                count++;
            }
            lastSeen.put(val, i);
        }

        return count;
    }
}
/*
class Solution {
    public int countSubarrays(int[] nums) {
        int c = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    c++;
                    break; // stop so nums[i] doesn't appear more than twice
                }
            }
        }

        return c;
    }
}*/   //Time Limit Exceeded