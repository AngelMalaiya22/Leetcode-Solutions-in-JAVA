class Solution {
    public boolean validPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                // Case 1: Skip the left character
                int l1 = left + 1, r1 = right;
                boolean skipLeft = true;
                while (l1 < r1) {
                    if (s.charAt(l1) != s.charAt(r1)) {
                        skipLeft = false;
                        break;
                    }
                    l1++;
                    r1--;
                }

                // Case 2: Skip the right character
                int l2 = left, r2 = right - 1;
                boolean skipRight = true;
                while (l2 < r2) {
                    if (s.charAt(l2) != s.charAt(r2)) {
                        skipRight = false;
                        break;
                    }
                    l2++;
                    r2--;
                }

                return skipLeft || skipRight;
            }
            left++;
            right--;
        }

        return true;
    }
}